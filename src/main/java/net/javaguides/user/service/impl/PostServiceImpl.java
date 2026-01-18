package net.javaguides.user.service.impl;

import net.javaguides.user.dto.PostDto;
import net.javaguides.user.entity.Post;
import net.javaguides.user.entity.User;
import net.javaguides.user.exceptions.BadRequestException;
import net.javaguides.user.exceptions.ResourceNotFoundException;
import net.javaguides.user.repository.PostRepository;
import net.javaguides.user.repository.UserRepository;
import net.javaguides.user.service.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    private PostRepository postRepository;
    private UserRepository userRepository;
    private ModelMapper modelMapper;

    public PostServiceImpl(PostRepository postRepository,
                           UserRepository userRepository,
                           ModelMapper modelMapper) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public PostDto addPost(Long userId, PostDto postDto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Post post = modelMapper.map(postDto, Post.class);
        post.setUser(user);

        Post savedPost = postRepository.save(post);

        PostDto savedPostDto = modelMapper.map(savedPost, PostDto.class);
        savedPostDto.setUserId(savedPost.getUser().getId());

        return savedPostDto;
    }

    @Override
    public PostDto getPostById(Long userId, Long postId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + userId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post not found with id: " + userId));


        if (!post.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException(
                    "This post doesnot belong to this user id"
            );
        }

        PostDto postDto = modelMapper.map(post, PostDto.class);

        return postDto;
    }


    @Override
    public List<PostDto> getAllPostsByUserId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + userId));

        List<Post> posts = postRepository.findByUserId(userId);

        return posts.stream().map((Post post) ->
                        modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PostDto updatePost(Long userId, Long postId, PostDto postDto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + userId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post not found with id: " + userId));


        if (!post.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException(
                    "This post doesnot belong to this user id"
            );
        }


        if (!post.getUser().getId().equals(user.getId())) {
            throw new BadRequestException(
                    "This post does not belong to the user with id " + userId
            );
        }

        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent());

        Post updatedPost = postRepository.save(post); // update

        return modelMapper.map(updatedPost, PostDto.class);


    }

    @Override
    public void deletePost(Long userId, Long postId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + userId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post not found with id: " + userId));


        if (!post.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException(
                    "This post doesnot belong to this user id"
            );
        }

             postRepository.delete(post);

    }
}