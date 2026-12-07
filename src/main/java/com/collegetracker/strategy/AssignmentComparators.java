package com.collegetracker.strategy;

import java.util.Comparator;

import com.collegetracker.model.Assignment;

final class AssignmentComparators {
    private AssignmentComparators() {}

    static Comparator<Assignment> dueDate() {
        return Comparator.comparing(Assignment::getDueDate,
                Comparator.nullsLast(Comparator.naturalOrder()));
    }

    static Comparator<Assignment> title() {
        return Comparator.comparing(Assignment::getTitle,
                String.CASE_INSENSITIVE_ORDER);
    }

    static Comparator<Assignment> stableTieBreakers() {
        return title().thenComparing(Assignment::getId);
    }
}
