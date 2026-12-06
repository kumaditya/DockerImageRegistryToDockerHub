package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {

}
