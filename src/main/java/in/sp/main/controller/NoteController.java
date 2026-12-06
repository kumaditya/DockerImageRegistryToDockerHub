package in.sp.main.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import in.sp.main.entity.Note;
import in.sp.main.repository.NoteRepository;

@RestController
@RequestMapping("/notes")
public class NoteController {

	private final NoteRepository noteRepository;

	public NoteController(NoteRepository noteRepository) {
		this.noteRepository = noteRepository;
	}

	@PostMapping
	public Note createNote(@RequestParam String text) {

		Note note = new Note(text);

		return noteRepository.save(note);
	}

}