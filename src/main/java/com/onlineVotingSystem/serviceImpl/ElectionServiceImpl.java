package com.onlineVotingSystem.serviceImpl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.onlineVotingSystem.daos.ElectionDao;
import com.onlineVotingSystem.entites.Election;
import com.onlineVotingSystem.services.ElectionService;

@Service
public class ElectionServiceImpl implements ElectionService{

	@Autowired
	public ElectionDao electionRepo;
	
	@Override
	public Election createElection(Election election) {
		// TODO Auto-generated method stub
		return electionRepo.save(election);
	}

	@Override
	public Optional<Election> getElectionById(Long ElectionId) {
		// TODO Auto-generated method stub
		return electionRepo.findById(ElectionId);
	}

	@Override
	public List<Election> getAllElections(Election election) {
		// TODO Auto-generated method stub
		return electionRepo.findAll();
	}

	@Override
	public Election updateElection(Election election) {
		// TODO Auto-generated method stub
		return electionRepo.save(election);
	}

	@Override
	public void deleteElectionById(Long electionId) {
		// TODO Auto-generated method stub
		electionRepo.deleteById(electionId);
	}


//		//Searching student Last Name by Unique
//		@Override
//		public List<String> getStudentAllUniqueLname() {
//			// TODO Auto-generated method stub
//			return studentRepo.findAll().stream().map(Student::getlName)
//					.distinct()
//					.collect(Collectors.toList());
//		}
//
//		//Custom query to count the number of students
//		@Override
//		public Long getStudentCount() {
//			// TODO Auto-generated method stub
//			return studentRepo.findAll().stream().count();
//		}
//
//		//how to find by F_Name of Student with start with "M"
//		@Override
//		public List<Student> getStudentWithFirstNameStartingWithM() {
//			return studentRepo.findAll().stream()
//					.filter(Student -> Student.getfName().startsWith("S"))
//					.toList();
//		}
//
//		//Create a list of Students who have attended more than 70% oc classes
//		@Override
//		public List<Student> getStudentHightAttendance() {
//			return studentRepo.findAll().stream()
//					.filter(Student -> Student.getAttendance() > 76).toList();
//		}
//
//		//Create a list of students who are in the "IT" department
//		@Override
//		public List<Student> getStudentITDepartment() {
//			// TODO Auto-generated method stub
//			return studentRepo.findAll().stream().filter(Student -> Student.getDepartment().equalsIgnoreCase("it"))
//					.toList();
//		}
//
//		//Count how many students belong to each department
//		@Override
//		public Map<String, Long> getStudentCountByDepartment() {
//			return studentRepo.findAll().stream()
//					.collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));
//		}
//
//		//Retrieve the last names of students with a specific email domain
//		@Override
//		public List<String> getLastNameByEmailDomain() {
//			return studentRepo.findAll().stream()
//					.filter(Student -> Student.getEmail().endsWith(".com"))
//					.map(Student::getlName).toList();
//		}
//		
//		//find the student with the highest Attendance
//		public Optional<Student> getStudentByHighestAttendance() {
//			return studentRepo.findAll().stream()
//					.max(Comparator.comparing(Student::getAttendance));
//		}
//		
//		//Get the average attendance percentage of student in each department
//		public Map<String,Double> getAverageAttendanceByDepartment(){
//			return studentRepo.findAll().stream()
//					.collect(Collectors.groupingBy(Student -> Student.getDepartment(),
//					Collectors.averagingDouble(Student::getAttendance)));
//		}
//		
//		//Sort Student by last name is ascending order
//		public List<Student> getStudentLastNameByAscendingOrder(){
//			return studentRepo.findAll().stream()
//					.sorted(Comparator.comparing(Student::getlName)).toList();
//		}
//		
//		//Group Students by their subjects and count the number of student per subject
//		public Map<String, Long> getStudentCountBySubject(){
//			return studentRepo.findAll().stream()
//			.collect(Collectors.groupingBy(Student -> Student.getSubject().toUpperCase(),Collectors.counting()));
//		}
//		
//		//Find All Student whose roll number is greater than 101020
//		public List<Student> getStudentWithRollGreaterThan101020(){
//			return studentRepo.findAll().stream().filter(Student-> Student.getRollNumber()>101020).toList();
//		}
//		
//		//Get students who are on "Java" or "Python" subjects
//		public List<Student> getStudentFromJavaAndPython(){
//			return studentRepo.findAll().stream()
//			.filter(Student -> Student.getSubject().equalsIgnoreCase("Java")|| Student.getSubject().equalsIgnoreCase("Python"))
//			.toList();
//		}
//		
//		
//		//Count how many students have an even roll number
//		public Long getStudentCountByEvenRollNumber(){
//			return studentRepo.findAll().stream()
//			.filter(Student -> Student.getRollNumber()%2==0)
//			.count();
//		}
}
