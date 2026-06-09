//package com.skyllx.firstwebapplication.todo;
//
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.ModelMap;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Controller
//public class ToDoController {
//    @Autowired
//    private ToDoService toDoService;
//
//    @RequestMapping("/todos-list")
//    public String returnTodos(ModelMap mapper){
//        List<ToDo> toDos=toDoService.findByUserName("siddu");
//        mapper.put("todos",toDos);
//        return "todosList";
//    }
//
//    @RequestMapping(value="/add-todo",method= RequestMethod.GET)
//    public String returnUpdatedTodos(@SessionAttribute String username,ModelMap mapper){
//        ToDo todo=new ToDo(0,"desc",username,LocalDate.now().plusYears(1),false);
//        mapper.put("todo",todo);
//        return "addtodo";
//    }
//    //1.add starter validation dependency to pom.xml file and import form lib code
//    @RequestMapping(value="/add-todo",method = RequestMethod.POST)
//    public String returnUpdatedTodosAfterAdding(@SessionAttribute String username, @Valid @ModelAttribute("todo") ToDo todo, BindingResult result,ModelMap mapper){
//
//        if(result.hasErrors()){
//            mapper.put("todo",todo);
//            return "addtodo";
//        }
//        System.out.println(username);
//        toDoService.addToDo(username,todo.getDescription(), LocalDate.now().plusYears(1),false);
//        return "redirect:todos-list";
//    }
//
//    @RequestMapping("/delete-todo")
//    public String deleteToDo(@RequestParam int id){
//        toDoService.deleteById(id);
//        return "redirect:todos-list";
//    }
//
//    @RequestMapping(value="/update-todo",method = RequestMethod.GET)
//    public String findToDo(@RequestParam int id,ModelMap mapper){
//        ToDo todo=toDoService.findById(id);
//        mapper.addAttribute("todo",todo);
//        //mapper.put("todo",todo);
//        return "redirect:add-todo";
//    }
//
//    @RequestMapping(value="/update-todo",method = RequestMethod.POST)
//    public String updateTodo(@SessionAttribute String username, @Valid @ModelAttribute("todo") ToDo todo, BindingResult result,ModelMap mapper){
//
//        if(result.hasErrors()){
//
//            return "addtodo";
//        }
//        toDoService.update(todo);
//        return "redirect:todos-list";
//    }
//
//}


package com.skyllx.firstwebapplication.todo;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ToDoController {

    @Autowired
    private ToDoService toDoService;

    @RequestMapping("/todos-list")
    public String returnTodos(@SessionAttribute("username") String username,
                              ModelMap mapper) {
        List<ToDo> toDos = toDoService.findByUserName(username);
        mapper.put("todos", toDos);
        return "todosList";
    }

    @RequestMapping(value = "/add-todo", method = RequestMethod.GET)
    public String addTodoPage(@SessionAttribute("username") String username,
                              ModelMap mapper) {
        ToDo todo = new ToDo(0, "",username, LocalDate.now().plusYears(1),
                false);
        mapper.put("todo", todo);
        return "addtodo";
    }

    @RequestMapping(value = "/add-todo", method = RequestMethod.POST)
    public String addTodo(@SessionAttribute("username") String username,
                          @Valid @ModelAttribute("todo") ToDo todo,
                          BindingResult result) {
        if (result.hasErrors()) {
            return "addtodo";
        }

        toDoService.addToDo(username, todo.getDescription(),
                todo.getTargetDate(), false);
        return "redirect:todos-list";
    }

    @RequestMapping("/delete-todo")
    public String deleteToDo(@RequestParam int id) {
        toDoService.deleteById(id);
        return "redirect:todos-list";
    }

    @RequestMapping(value = "/update-todo", method = RequestMethod.GET)
    public String updateTodoPage(@RequestParam int id,
                                 ModelMap mapper) {
        ToDo todo = toDoService.findById(id);
        mapper.addAttribute("todo", todo);
        return "addtodo";
    }

    @RequestMapping(value = "/update-todo", method = RequestMethod.POST)
    public String updateTodo(@SessionAttribute("username") String username,
                             @Valid @ModelAttribute("todo") ToDo todo,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "addtodo";
        }

        todo.setUsername(username);
        toDoService.update(todo);
        return "redirect:todos-list";
    }
}
