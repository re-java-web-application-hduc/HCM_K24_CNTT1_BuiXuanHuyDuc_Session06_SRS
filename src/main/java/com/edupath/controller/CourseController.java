package com.edupath.controller;

import com.edupath.model.Course;
import com.edupath.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/course")
public class CourseController {

    // LIST + FILTER
    @GetMapping("/list")
    public String list(
            @RequestParam(value = "level",defaultValue = "") String level,
            @RequestParam(value = "maxPrice",defaultValue = "99999999") double maxPrice,
            Model model) {

        List<Course> list = CourseRepository.getAll();

        List<Course> filtered = list.stream()
                .filter(c -> level.isEmpty() || c.getLevel().equalsIgnoreCase(level))
                .filter(c -> c.getPrice() <= maxPrice)
                .collect(Collectors.toList());

        model.addAttribute("courses", filtered);

        if (filtered.isEmpty()) {
            model.addAttribute("message", "Hiện chưa có lớp học phù hợp với trình độ này");
        }

        return "course-list";
    }

    // DETAIL
    @GetMapping("/detail/{code}")
    public String detail(@PathVariable("code") String code, Model model) {

        Course course = CourseRepository.getAll().stream()
                .filter(c -> c.getCode().equals(code))
                .findFirst()
                .orElse(null);

        if (course == null) return "redirect:/course/list";

        model.addAttribute("course", course);
        return "course-detail";
    }

    // FORM
    @GetMapping("/edit/{code}")
    public String edit(@PathVariable("code") String code, Model model) {

        Course course = CourseRepository.getAll().stream()
                .filter(c -> c.getCode().equals(code))
                .findFirst()
                .orElse(null);

        model.addAttribute("course", course);
        return "course-form";
    }

    // UPDATE (PRG)
    @PostMapping("/update")
    public String update(@ModelAttribute Course course) {
        return "redirect:/course/list";
    }

    // DELETE
    @PostMapping("/delete/{code}")
    public String delete(@PathVariable("code") String code, Model model) {

        Course course = CourseRepository.getAll().stream()
                .filter(c -> c.getCode().equals(code))
                .findFirst()
                .orElse(null);

        if (course != null && course.getStudentCount() > 0) {
            model.addAttribute("error", "Không thể hủy khóa học đã có học viên đăng ký");
            return list("", 99999999, model);
        }

        return "redirect:/course/list";
    }
}