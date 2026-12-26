package main.dispatchers;


import main.enums.DispatcherEnum;
import main.models.Rectangle;
import main.views.RectangleInfo;

public class RectangleDispatcher {
	
	private final Rectangle rectangle;
	private final RectangleInfo rectangleInfo;
	
	public RectangleDispatcher(Rectangle rectangle, RectangleInfo rectangleInfo) {
		this.rectangle = rectangle;
		this.rectangleInfo = rectangleInfo;
	}
	
	public DispatcherEnum dispatcher(int choice) {
		switch (choice) {
			case 1: { rectangleInfo.perimeterInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.perimeter()); break; }
			case 2: { rectangleInfo.areaInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.area()); break; }
			case 3: { rectangleInfo.diagonalInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.diagonal()); break; }
			case 4: { rectangleInfo.circumscribeCircleInfo(rectangle.diagonal(), rectangle.circumscribeCircle()); break; }
			case 5: { rectangleInfo.inscribeCircleInfo(rectangle.getSideA(), rectangle.inscribeCircle()); break; }
			case 6: { return DispatcherEnum.NEW_PARAMS; }
			case 7: { return DispatcherEnum.EXIT_DISPATCHER; }
			default: { return DispatcherEnum.INPUT_INCORRECT; }
		}
		
		return DispatcherEnum.EXIT_DISPATCHER;
	}
}
