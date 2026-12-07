package com.collegetracker.strategy;

import java.util.Comparator;

import com.collegetracker.model.Assignment;

/** Groups pending work before completed work, then orders each group by date. */
public final class CompletionSortStrategy implements AssignmentSortStrategy {
    @Override
    public String key() {
        return "completion";
    }

    @Override
    public Comparator<Assignment> comparator() {
        return Comparator.comparing(Assignment::isCompleted)
                .thenComparing(AssignmentComparators.dueDate())
                .thenComparing(AssignmentComparators.stableTieBreakers());
    }
}
