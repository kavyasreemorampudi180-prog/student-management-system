package com.example.studentmanagement.service1;
import java.util.List;
import org.springframework.data.domain.Page;
import com.example.studentmanagement.dto.EnrollmentSummaryDTO;
import com.example.studentmanagement.dto.StudentDTO;


public interface StudentService {
	
	boolean existsByEmailIgnoreCase(String email);
	
	boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

	StudentDTO createStudent(StudentDTO studentDTO);
	
	Page<StudentDTO> getStudents(int page, int size);
	
	StudentDTO getStudentById(Long id);
	
	StudentDTO updateStudent(Long id, StudentDTO studentDTO);
	
	List<StudentDTO> getAllStudents();
	
	void deleteStudent(Long id);

}
