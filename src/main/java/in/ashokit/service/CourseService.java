package in.ashokit.service;

import java.util.List;

import in.ashokit.entity.Course;

public interface CourseService {
	
	public String upsert(Course course); 
	
	public Course getById(Integer cid);
	
	public List<Course> getAllCourse();
	
	public String deleteById(Integer cid);
	
}

//insert(save) + update, If single method is performing both insert and update that method is called upsert() & 
//it is also called polymorphic method.