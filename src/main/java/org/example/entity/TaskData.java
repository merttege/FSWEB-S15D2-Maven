package org.example.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TaskData {
    private Set<Task> annsTasks;
    private Set<Task> bobsTasks;
    private Set<Task> carolsTasks;
    private Set<Task> unassignedTasks;

    public TaskData(Set<Task> annsTasks, Set<Task> bobsTasks, Set<Task> carolsTasks, Set<Task> unassignedTasks){
        this.annsTasks = annsTasks;
        this.bobsTasks = bobsTasks;
        this.carolsTasks = carolsTasks;
        this.unassignedTasks = unassignedTasks;
    }

    public Set<Task> getTasks(String employee){
        if (employee.equals("ann")){
            return annsTasks;
        } else if (employee.equals("bob")) {
            return bobsTasks;
        } else if (employee.equals("carol")) {
            return carolsTasks;
        } else if (employee.equals("all")) {
            Set<Task> allTasks = new HashSet<>();
            allTasks.addAll(annsTasks);
            allTasks.addAll(bobsTasks);
            allTasks.addAll(carolsTasks);
            return allTasks;
        }else {
            return new HashSet<>();
        }
    }
    public Set<Task> getUnion(List<Set<Task>> taskList){
        Set<Task> unionSet = new HashSet<>();
        for(Set<Task> task : taskList){
            unionSet.addAll(task);
        }
        return unionSet;
    }
    public Set<Task> getIntersection(Set<Task> taskSet, Set<Task> taskSet2){
        Set<Task> intersectSet = new HashSet<>(taskSet);
        intersectSet.retainAll(taskSet2);
        return intersectSet;

    }
    public Set<Task> getDifferences(Set<Task> taskSet, Set<Task> taskSet2){
        Set<Task> differenceSet = new HashSet<>(taskSet);
        differenceSet.removeAll(taskSet2);
        return differenceSet;
    }

    public Set<Task> getUnion(Set<Task> taskSet, Set<Task> taskSet2) {
        return getUnion(List.of(taskSet, taskSet2));
    }

}
