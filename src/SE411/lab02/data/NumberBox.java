package SE411.lab02.data;

public class NumberBox<T extends Number> {

	private T element;
	
	public NumberBox(T _element) {
		element = _element;
		
	}

	public T getElement() {
		return element;
	}

	public void setElement(T element) {
		this.element = element;
	}
	
	
}
