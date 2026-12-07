package com.collegetracker.strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.collegetracker.model.Assignment;

/** Strategy contract for ordering assignments without changing persistence. */
public interface AssignmentSortStrategy {
    String key();

    Comparator<Assignment> comparator();

    default List<Assignment> sort(List<Assignment> assignments) {
        List<Assignment> sorted = new ArrayList<>(assignments);
        sorted.sort(comparator());
        return sorted;
    }
}
