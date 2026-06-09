package com.skyllx.firstwebapplication.todo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class ToDoService {

    static private List<ToDo> todos=new ArrayList<>();

    static private int todoCount=0;
    static{
        todos.add(new ToDo(++todoCount,"Meet Rashmika",
                "siddu", LocalDate.now().plusYears(1),false));

        todos.add(new ToDo(++todoCount,"Meet siddu",
                "siddu", LocalDate.now().plusYears(1),false));

        todos.add(new ToDo(++todoCount,"Meet ManjunathSwamy",
                "siddu", LocalDate.now().plusYears(1),false));

        todos.add(new ToDo(++todoCount,"Meet Darshan",
                "siddu", LocalDate.now().plusYears(1),false));

        todos.add(new ToDo(++todoCount,"kill siddu",
                "siddu", LocalDate.now().plusYears(1),false));

    }

    public List<ToDo> findByUserName(String name){

        return todos;
    }

    public void addToDo( String username, String description,LocalDate targetDate, boolean done){
        ToDo todo=new ToDo(++todoCount,username,description,targetDate.now(),done);
        todos.add(todo);
    }

    public void deleteById(int id) {
        //predicate is used for the usage of unnecessary if block
        Predicate<ToDo> predicate=todos->todos.getId()==id;
        todos.removeIf(predicate);
    }

    public ToDo findById(int id) {
        //to avoid null pointer exception we make use of  optional
        Predicate<ToDo> predicate=todos->todos.getId()==id;
        ToDo todo=todos.stream().filter(predicate).findFirst().get();
        return todo;

    }

    public void update(@Valid ToDo todo) {
        deleteById(todo.getId());
        todos.add(todo);
    }
}
