package com.elearn.app.services;

import com.elearn.app.dtos.CourseDto;
import com.elearn.app.entities.Course;
import com.elearn.app.exceptions.ResourceNotFoundException;
import com.elearn.app.repositories.CourseRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private CourseRepo courseRepo;

    private ModelMapper modelMapper;

    public CourseServiceImpl(CourseRepo courseRepo, ModelMapper modelMapper) {
        this.courseRepo = courseRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public CourseDto create(CourseDto courseDto) {
        Course savedCourse = courseRepo.save(this.dtoToEntity(courseDto));
        return entityToDto(savedCourse);
    }

    @Override
    public List<CourseDto> getAll() {

        List<Course> courses = courseRepo.findAll();

        //all courses into course dto[list]
        //using stream

        //If you are using Java 8 to Java 15:
//        List<CourseDto> courseDtoList = courses.stream()
//                .map(course -> entityToDto(course)).
//                collect(Collectors.toList());

        //If you are using Java 16 or later:
        List<CourseDto> courseDtoList = courses.stream().map(course -> entityToDto(course)).toList();

        return List.of();
    }

    @Override
    public CourseDto update(CourseDto courseDto, String courseId) {
        return null;
    }

    @Override
    public void delete(String courseId) {

        Course course = courseRepo.findById(courseId).orElseThrow(()-> new ResourceNotFoundException("Course not Found"));
        courseRepo.delete(course);
    }

    @Override
    public List<CourseDto> searchByTitle(String titleKeyword) {
        return List.of();
    }

    public CourseDto entityToDto(Course course) {
//        CourseDto courseDto = new CourseDto();
//        courseDto.setId(course.getId());
//        courseDto.setTitle(course.getTitle());
        //etc.. according to need  but we are going to use modelmapper concept

        CourseDto courseDto = modelMapper.map(course, CourseDto.class);
        return courseDto;
    }

    public Course dtoToEntity(CourseDto courseDto) {
//        Course course = new Course();
//        course.setId(courseDto.getId());
        //etc....also doing for the rest of the fields become we time consuming task
        Course course = modelMapper.map(courseDto, Course.class);

        return course;
    }
}
