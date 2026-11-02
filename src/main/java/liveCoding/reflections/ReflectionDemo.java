package liveCoding.reflections;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class ReflectionDemo {
    static void main() throws InvocationTargetException, IllegalAccessException {
        testPrimer();
//        Student student = new Student(15, "ИТ", "Васька", "Пупкин");
//
//        Class<?> studetnClass = Student.class;
//        Field[] fields = studetnClass.getDeclaredFields();
//
//        List<Student> studentList = List.of(student);
//        studentList.stream().filter(student1 -> {
//            try {
//                Object object = studetnClass.getMethod("getName").invoke(student1);
//                if (object.equals("Васька")) {
//                    System.out.println("Васька");
//                    return true;
//                }
//            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
//                e.printStackTrace();
//            }
//            return false;
//        }).toList();
//        for (Field field : fields) {
//            field.setAccessible(true);
//            System.out.println(field.getName());
//            System.out.println(field.getType());
//        }
    }

    public static void testPrimer() throws InvocationTargetException, IllegalAccessException {
        Student student = new Student(15, "Pumper", "Васька", "Пупкин");

        Class<?> studetnClass = Student.class;
        Method[] methods = studetnClass.getDeclaredMethods();
        for (Method method : methods) {
//            System.out.println(method.getName());
            System.out.println(method.toString());
            if (method.getName().startsWith("get")) {
                System.out.println(method.invoke(student));
            }
            if (method.isAnnotationPresent(AnnotationDemo.class)) {
                System.out.println(method.invoke(student));
            }
        }
    }
}
