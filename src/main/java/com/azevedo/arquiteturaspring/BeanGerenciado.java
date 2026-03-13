package com.azevedo.arquiteturaspring;

import com.azevedo.arquiteturaspring.todos.TodoEntity;
import com.azevedo.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Lazy(false)
@Component
@Scope(BeanDefinition.SCOPE_SINGLETON) // request, session, application
public class BeanGerenciado {

    @Autowired
    private TodoValidator todoValidator;

    @Autowired
    public BeanGerenciado(TodoValidator todoValidator) {
        this.todoValidator = todoValidator;
    }

    public void utilizar(){
        var todo = new TodoEntity();
        todoValidator.validar(todo);
    }

    @Autowired
    public void setTodoValidator(TodoValidator todoValidator){
        this.todoValidator = todoValidator;
    }

}
