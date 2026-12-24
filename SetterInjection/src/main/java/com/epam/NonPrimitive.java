package com.epam;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class NonPrimitive {
    private List<String> subjects;
    private Set<String> skills;
    private Map<String, Integer> marks;


    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }


    public Map<String, Integer> getMarks() {
        return marks;
    }

    public void setMarks(Map<String, Integer> marks) {
        this.marks = marks;
    }



}
