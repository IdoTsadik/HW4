package il.ac.tau.cs.software1.starfleet.view;

/*
 * The code that runs when the user asks the view for something. DO NOT CHANGE THIS FILE.
 *
 * T is the type of what the view passes to that code: for example, the ship that the user
 * selected. This is a functional interface (it has a single method), so a lambda expression
 * can be used wherever a ViewCallback is expected.
 */
public interface ViewCallback<T> {
	public void call(T argument);
}
