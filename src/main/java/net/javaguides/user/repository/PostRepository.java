package net.javaguides.user.repository;

import net.javaguides.user.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository  extends JpaRepository<Post , Long> {

   List<Post> findByUserId(Long userId) ;
}
