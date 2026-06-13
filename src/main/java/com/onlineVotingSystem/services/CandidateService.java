package com.onlineVotingSystem.services;

import java.util.List;
import java.util.Optional;
import com.onlineVotingSystem.entites.Candidate;


public interface CandidateService {

	public Candidate createCandidate(Candidate candidate);
	public Optional<Candidate> getCandidateById(Long candidateId);
	public List<Candidate> getAllCandidates(Candidate candidate);
	public Candidate updateCandidate(Candidate candidate);
	public void deleteCandidateById(Long candidateId);
	
	
//	
//	//Native SQL query to fetch unique first names
//    @Query(value = "SELECT DISTINCT fname FROM student", nativeQuery = true)
//	public List<String> getAllStudentUniqueFirstNames();
//    
//    //Native SQL query to fetch unique last names
//    @Query(value = "SELECT DISTINCT lname FROM student", nativeQuery = true)
//	public List<String> getStudentAllUniqueLname();
//	
//    //Custom query to count the number of students
//    @Query("SELECT COUNT(s) FROM Student s")
//	public Long getStudentCount();
//    
//    //Filter students with the first name starting with the letter "M"
//    @Query(value = "SELECT * FROM student WHERE f_name LIKE 'M%'")
//    public List<Student> getStudentWithFirstNameStartingWithM();
//	
//    @Query(value = "SELECT * FROM student WHERE attendance > 70;")
//    public List<Student> getStudentHightAttendance();
//    
//    public List<Student> getStudentITDepartment();
//    
//    public Map<String, Long> getStudentCountByDepartment();
//    
//    public List<String> getLastNameByEmailDomain();
//    
//    public Optional<Student> getStudentByHighestAttendance();
//    
//    public Map<String, Double> getAverageAttendanceByDepartment();    
//    
//    public List<Student> getStudentLastNameByAscendingOrder();
//    
//    public Map<String, Long> getStudentCountBySubject();
//    
//    public List<Student> getStudentWithRollGreaterThan101020();
//    
//    public List<Student> getStudentFromJavaAndPython();
//    
//    public Long getStudentCountByEvenRollNumber();
    
//	public List<Student> findByNameIs(String name);
//
//	public List<Student> findByNameEquals(String name);
//
//	public List<Student> findByRollNumber(String rollNumber);
//
//	public List<Student> findByUniversity(String university);
//
//	public List<Student> findByNameAndRollNumber(String name, String rollNumber);
//
//	public List<Student> findByRollNumberIn(List<String> rollNumbers);
//
//	public List<Student> findByRollNumberNotIn(List<String> rollNumbers);
//
//	public List<Student> findByRollNumberBetween(String start, String end);
//
//	public List<Student> findByNameNot(String name);
//
//	public List<Student> findByNameContainingIgnoreCase(String name);
//
//	public List<Student> findByNameLike(String name);
//
//	public List<Student> findByRollNumberGreaterThan(String rollnumber);
//
//	public List<Student> findByRollNumberLessThan(String rollnumber);
//
//	@Query("select s from Student s where s.name = ?1")
//	List<Student> findStudents(String name);
//
//	@Query(value = "select * from Student s where s.name = ?1", nativeQuery = true)
//	List<Student> findStudentsUsingNativeQuery(String name);
//
//	List<Student> findAllOrderedByNameDescending();
}
