package in.ashokit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Course;
import in.ashokit.repo.CourseRepository;

@Service //to represent this service class as spring bean using @Service annotation, inside service class injecting repo. interface, this interface does not have implementation, jpa will provide the implementation. jpa will create impl. at run time & it will inject impl obj. into our service bean in the run time.
public class CourseServiceImpl implements CourseService {
	
	@Autowired // this service should talk to repo so repo injected into service through @Autowired
	private CourseRepository courseRepo; // CourseRepository is an interface, 

	@Override
	public String upsert(Course course) {
		courseRepo.save(course);  // if the passing entity obj contain PK value then it will update the record & if not have PK then insert the new record
		return "success";
	}

	@Override
	public Course getById(Integer cid) {
		Optional<Course> findById = courseRepo.findById(cid); //this method returning Optional<> object, this obj introduced in java1.8 to avoid NullPointerException
		
		if(findById.isPresent()) { //in optional 1st we need to check our entity obj are present or not if not present return  null.
			return findById.get();  //we can get the record by calling get()
		}
		return null;
	}

	@Override
	public List<Course> getAllCourse() {
		return courseRepo.findAll();
	}

	@Override
	public String deleteById(Integer cid) {
		if(courseRepo.existsById(cid)) {  //existById() present in jpa repo., 1st we check whether given records are present or not, if present then delete it
			courseRepo.deleteById(cid);
			return "Delete success";
		}else {
			return "No record found";
		}
	}
}
