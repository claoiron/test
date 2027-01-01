package org.example;

public class Subject {
    int age;
    String name;
    String grader;
    public Subject(int age, String name, String grader) {
        this.age = age;
        this.name = name;
        this.grader = grader;
    } /*有参数构造方法*/
    public Subject() {
    } // 无参构造：允许 new subject() 先创建空对象，之后再赋值

}

