package il.ac.tau.cs.software1.starfleet.model;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/*
 * A helper of the tests that check the design requirements of Part B (it has no tests of
 * its own). It uses "reflection": code that looks at the classes of the program itself.
 * You do not need to understand it in order to solve the assignment.
 */
class Design {

    /*
     * Returns the class in which the code of the given method (with no parameters) is written,
     * for objects of the given class: the class itself, or the nearest superclass that
     * implements the method. Returns null if neither the class nor its superclasses implement
     * such a method.
     *
     * For example, if Dog extends Animal, and only Animal has code for getName(), then
     * classThatImplements(Dog.class, "getName") returns Animal.class.
     */
    static Class<?> classThatImplements(Class<?> type, String methodName) {
        for (Class<?> current = type; current != null; current = current.getSuperclass()) {
            for (Method method : current.getDeclaredMethods()) {
                // Abstract methods have no code. Synthetic methods are methods that the
                // compiler sometimes adds to a class by itself: nobody wrote them.
                if (method.getName().equals(methodName) && method.getParameterCount() == 0
                        && !Modifier.isAbstract(method.getModifiers()) && !method.isSynthetic()) {
                    return current;
                }
            }
        }
        return null;
    }
}
