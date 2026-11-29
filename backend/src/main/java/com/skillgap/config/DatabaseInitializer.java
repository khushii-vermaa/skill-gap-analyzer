package com.skillgap.config;

import com.skillgap.entity.*;
import com.skillgap.enums.ProficiencyLevel;
import com.skillgap.enums.Role;
import com.skillgap.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseInitializer.class);

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final SkillCategoryRepository categoryRepository;
    private final SkillRepository skillRepository;
    private final JobRoleRepository jobRoleRepository;
    private final JobRoleSkillRepository jobRoleSkillRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public DatabaseInitializer(
            UserRepository userRepository,
            StudentRepository studentRepository,
            SkillCategoryRepository categoryRepository,
            SkillRepository skillRepository,
            JobRoleRepository jobRoleRepository,
            JobRoleSkillRepository jobRoleSkillRepository,
            BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.categoryRepository = categoryRepository;
        this.skillRepository = skillRepository;
        this.jobRoleRepository = jobRoleRepository;
        this.jobRoleSkillRepository = jobRoleSkillRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        try {
            seedUsers();
            seedCategoriesAndSkills();
            seedJobRoles();
            log.info("Database auto-initialization check completed.");
        } catch (Exception e) {
            log.warn("Database initialization notice: {}", e.getMessage());
        }
    }

    private void seedUsers() {
        // 1. Admin
        User admin = userRepository.findByEmail("admin@skillgap.edu").orElseGet(User::new);
        admin.setUsername("admin");
        admin.setEmail("admin@skillgap.edu");
        admin.setPassword(passwordEncoder.encode("Admin@123"));
        admin.setRole(Role.ADMIN);
        admin.setActive(true);
        userRepository.save(admin);

        // 2. Demo Student Aarav
        User studentUser = userRepository.findByEmail("aarav@student.edu").orElseGet(User::new);
        studentUser.setUsername("aarav_shah");
        studentUser.setEmail("aarav@student.edu");
        studentUser.setPassword(passwordEncoder.encode("Student@123"));
        studentUser.setRole(Role.STUDENT);
        studentUser.setActive(true);
        userRepository.save(studentUser);

        if (studentRepository.findByUserId(studentUser.getId()).isEmpty()) {
            Student student = new Student();
            student.setUser(studentUser);
            student.setFullName("Aarav Shah");
            student.setPhone("9876543210");
            student.setCollege("Engineering College");
            student.setDepartment("Computer Science");
            student.setAcademicYear("3rd Year");
            student.setGraduationYear(2026);
            student.setCgpa(8.5);
            studentRepository.save(student);
        }

        // 3. Demo Student Yash
        User yashUser = userRepository.findByEmail("lesgoyash@gmail.com").orElseGet(User::new);
        yashUser.setUsername("yash");
        yashUser.setEmail("lesgoyash@gmail.com");
        yashUser.setPassword(passwordEncoder.encode("Student@123"));
        yashUser.setRole(Role.STUDENT);
        yashUser.setActive(true);
        userRepository.save(yashUser);

        if (studentRepository.findByUserId(yashUser.getId()).isEmpty()) {
            Student yashStudent = new Student();
            yashStudent.setUser(yashUser);
            yashStudent.setFullName("Yash");
            yashStudent.setPhone("9876543211");
            yashStudent.setCollege("Engineering College");
            yashStudent.setDepartment("Information Technology");
            yashStudent.setAcademicYear("4th Year");
            yashStudent.setGraduationYear(2026);
            yashStudent.setCgpa(8.8);
            studentRepository.save(yashStudent);
        }
    }

    private void seedCategoriesAndSkills() {
        if (categoryRepository.count() > 0 && skillRepository.count() > 0) return;

        Map<String, List<String>> categoriesMap = new LinkedHashMap<>();
        categoriesMap.put("Programming Languages", List.of("Java", "Python", "JavaScript", "C++", "TypeScript"));
        categoriesMap.put("Data Structures and Algorithms", List.of("Data Structures", "Algorithms"));
        categoriesMap.put("Database Management", List.of("SQL", "MySQL", "MongoDB", "PostgreSQL"));
        categoriesMap.put("Web Development", List.of("HTML & CSS", "React", "Node.js", "REST APIs"));
        categoriesMap.put("Frameworks", List.of("Spring Boot", "Express.js", "Django"));
        categoriesMap.put("Operating Systems", List.of("Linux & Bash", "Memory Mgmt"));
        categoriesMap.put("Computer Networks", List.of("TCP/IP & HTTP", "DNS & Routing"));
        categoriesMap.put("Software Engineering", List.of("Git & GitHub", "Design Patterns", "Unit Testing"));
        categoriesMap.put("Cloud and DevOps", List.of("Docker", "Kubernetes", "CI/CD Pipelines", "AWS Basics"));
        categoriesMap.put("Data Science and Machine Learning", List.of("Pandas & NumPy", "Scikit-Learn", "Deep Learning"));
        categoriesMap.put("Soft Skills & Analysis", List.of("Technical Writing", "Presentation", "Critical Thinking", "Teamwork"));

        List<SkillCategory> existingCategories = categoryRepository.findAll();

        for (Map.Entry<String, List<String>> entry : categoriesMap.entrySet()) {
            SkillCategory cat = existingCategories.stream()
                    .filter(c -> c.getCategoryName().equalsIgnoreCase(entry.getKey()))
                    .findFirst()
                    .orElseGet(() -> {
                        SkillCategory c = new SkillCategory();
                        c.setCategoryName(entry.getKey());
                        c.setDescription(entry.getKey() + " domain");
                        return categoryRepository.save(c);
                    });

            for (String skillName : entry.getValue()) {
                if (skillRepository.findBySkillNameIgnoreCase(skillName).isEmpty()) {
                    Skill skill = new Skill();
                    skill.setSkillName(skillName);
                    skill.setCategory(cat);
                    skill.setDescription(skillName + " core competency");
                    skillRepository.save(skill);
                }
            }
        }
    }

    private void seedJobRoles() {
        if (jobRoleRepository.count() > 0) return;

        createJobRole("Java Backend Developer", "Designs and scales enterprise microservices using Java and Spring Boot",
                Map.of("Java", ProficiencyLevel.ADVANCED, "Spring Boot", ProficiencyLevel.INTERMEDIATE, "SQL", ProficiencyLevel.INTERMEDIATE, "Data Structures", ProficiencyLevel.INTERMEDIATE, "REST APIs", ProficiencyLevel.INTERMEDIATE, "Git & GitHub", ProficiencyLevel.INTERMEDIATE, "Docker", ProficiencyLevel.BEGINNER));

        createJobRole("Full Stack Developer", "Builds responsive client interfaces and robust backend APIs",
                Map.of("JavaScript", ProficiencyLevel.ADVANCED, "React", ProficiencyLevel.ADVANCED, "Node.js", ProficiencyLevel.INTERMEDIATE, "SQL", ProficiencyLevel.INTERMEDIATE, "HTML & CSS", ProficiencyLevel.ADVANCED, "Git & GitHub", ProficiencyLevel.INTERMEDIATE));

        createJobRole("Frontend Engineer", "Specializes in modern React web applications and state architecture",
                Map.of("JavaScript", ProficiencyLevel.ADVANCED, "React", ProficiencyLevel.ADVANCED, "HTML & CSS", ProficiencyLevel.ADVANCED, "TypeScript", ProficiencyLevel.INTERMEDIATE, "REST APIs", ProficiencyLevel.INTERMEDIATE, "Git & GitHub", ProficiencyLevel.INTERMEDIATE));

        createJobRole("DevOps / Cloud Engineer", "Automates CI/CD delivery, container orchestration, and cloud infrastructure",
                Map.of("Docker", ProficiencyLevel.ADVANCED, "Kubernetes", ProficiencyLevel.INTERMEDIATE, "CI/CD Pipelines", ProficiencyLevel.ADVANCED, "Linux & Bash", ProficiencyLevel.ADVANCED, "AWS Basics", ProficiencyLevel.INTERMEDIATE, "Git & GitHub", ProficiencyLevel.ADVANCED));

        createJobRole("Software Development Engineer", "Generalist engineering role focusing on DSA, clean code, and algorithms",
                Map.of("Data Structures", ProficiencyLevel.ADVANCED, "Algorithms", ProficiencyLevel.ADVANCED, "Java", ProficiencyLevel.INTERMEDIATE, "SQL", ProficiencyLevel.INTERMEDIATE, "Design Patterns", ProficiencyLevel.INTERMEDIATE, "Git & GitHub", ProficiencyLevel.INTERMEDIATE));
    }

    private void createJobRole(String title, String description, Map<String, ProficiencyLevel> requiredSkills) {
        JobRole role = new JobRole();
        role.setRoleName(title);
        role.setDescription(description);
        JobRole savedRole = jobRoleRepository.save(role);

        for (Map.Entry<String, ProficiencyLevel> entry : requiredSkills.entrySet()) {
            skillRepository.findBySkillNameIgnoreCase(entry.getKey()).ifPresent(skill -> {
                JobRoleSkill jrs = new JobRoleSkill();
                jrs.setJobRole(savedRole);
                jrs.setSkill(skill);
                jrs.setRequiredProficiency(entry.getValue());
                jrs.setImportanceWeight(4);
                jobRoleSkillRepository.save(jrs);
            });
        }
    }
}
