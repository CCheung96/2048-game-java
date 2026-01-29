import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GridTest {

  @Test
  public void testShiftUpSimple(){
    Grid grid = new Grid();

    grid.setCells(new int[][]{
      {0, 0, 0, 0},
      {2, 0, 0, 0},
      {0, 0, 0, 0},
      {0, 0, 0, 0}
    });

    grid.handleShift("w");

    double[][] expected = {
      {2, 0, 0, 0},
      {0, 0, 0, 0},
      {0, 0, 0, 0},
      {0, 0, 0, 0}
    };

    assertArrayEquals(expected, grid.getCells());
  }
  
}
