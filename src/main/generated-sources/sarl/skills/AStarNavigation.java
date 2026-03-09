package skills;

import io.sarl.lang.core.Agent;
import io.sarl.lang.core.Skill;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.function.ToDoubleFunction;
import mappa.Cell;
import mappa.CityMap;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;

@SarlSpecification("0.15")
@SarlElementType(22)
@XbaseGenerated
@SuppressWarnings("all")
public class AStarNavigation extends Skill implements PathFinding {
  @SarlSpecification("0.15")
  @SarlElementType(10)
  @XbaseGenerated
  private static class Node {
    public final Cell cell;

    public final Double fScore;

    public Node(final Cell c, final Double f) {
      this.cell = c;
      this.fScore = f;
    }

    @Override
    @Pure
    @SyntheticMember
    public boolean equals(final Object obj) {
      if (this == obj)
        return true;
      if (obj == null)
        return false;
      if (getClass() != obj.getClass())
        return false;
      Node other = (Node) obj;
      if (other.fScore == null) {
        if (this.fScore != null)
          return false;
      } else if (this.fScore == null)
        return false;
      if (other.fScore != null && Double.doubleToLongBits(other.fScore.doubleValue()) != Double.doubleToLongBits(this.fScore.doubleValue()))
        return false;
      return super.equals(obj);
    }

    @Override
    @Pure
    @SyntheticMember
    public int hashCode() {
      int result = super.hashCode();
      final int prime = 31;
      result = prime * result + Objects.hashCode(this.fScore);
      return result;
    }
  }

  public List<Cell> computePath(final Cell start, final Cell target, final CityMap map, final boolean isEthical) {
    final ToDoubleFunction<AStarNavigation.Node> _function = (AStarNavigation.Node n) -> {
      return ((n.fScore) == null ? 0 : (n.fScore).doubleValue());
    };
    Comparator<AStarNavigation.Node> _comparingDouble = Comparator.<AStarNavigation.Node>comparingDouble(_function);
    final PriorityQueue<AStarNavigation.Node> openSet = new PriorityQueue<AStarNavigation.Node>(_comparingDouble);
    final HashMap<Cell, Double> gScore = new HashMap<Cell, Double>();
    final HashMap<Cell, Cell> cameFrom = new HashMap<Cell, Cell>();
    gScore.put(start, Double.valueOf(0.0));
    double _heuristic = this.heuristic(start, target);
    AStarNavigation.Node _node = new AStarNavigation.Node(start, Double.valueOf(_heuristic));
    openSet.add(_node);
    final HashSet<Cell> visited = new HashSet<Cell>();
    while ((!openSet.isEmpty())) {
      {
        final AStarNavigation.Node currentWrapper = openSet.poll();
        final Cell current = currentWrapper.cell;
        boolean _equals = current.equals(target);
        if (_equals) {
          return this.reconstructPath(cameFrom, current);
        }
        visited.add(current);
        final List<Cell> neighbors = map.getNeighbors(current);
        for (final Cell neighbor : neighbors) {
          boolean _contains = visited.contains(neighbor);
          if ((!_contains)) {
            final double cost = neighbor.getMovementCost(isEthical);
            boolean _isInfinite = Double.isInfinite(cost);
            if ((!_isInfinite)) {
              double _xifexpression = (double) 0;
              if (((current.getX() != neighbor.getX()) && (current.getY() != neighbor.getY()))) {
                _xifexpression = 1.414;
              } else {
                _xifexpression = 1.0;
              }
              final double dist = _xifexpression;
              Double _orDefault = gScore.getOrDefault(current, Double.valueOf(Double.MAX_VALUE));
              final double tentativeG = (((_orDefault) == null ? 0 : (_orDefault).doubleValue()) + (cost * dist));
              Double _orDefault_1 = gScore.getOrDefault(neighbor, Double.valueOf(Double.MAX_VALUE));
              if ((tentativeG < _orDefault_1.doubleValue())) {
                cameFrom.put(neighbor, current);
                gScore.put(neighbor, Double.valueOf(tentativeG));
                double _heuristic_1 = this.heuristic(neighbor, target);
                final double f = (tentativeG + _heuristic_1);
                AStarNavigation.Node _node_1 = new AStarNavigation.Node(neighbor, Double.valueOf(f));
                openSet.add(_node_1);
              }
            }
          }
        }
      }
    }
    return new ArrayList<Cell>();
  }

  @Pure
  private double heuristic(final Cell a, final Cell b) {
    int _x = a.getX();
    int _x_1 = b.getX();
    double _pow = Math.pow((_x - _x_1), 2);
    int _y = a.getY();
    int _y_1 = b.getY();
    double _pow_1 = Math.pow((_y - _y_1), 2);
    return Math.sqrt((_pow + _pow_1));
  }

  private List<Cell> reconstructPath(final HashMap<Cell, Cell> cameFrom, final Cell currentIn) {
    Cell current = currentIn;
    final ArrayList<Cell> path = new ArrayList<Cell>();
    path.add(current);
    while (cameFrom.containsKey(current)) {
      {
        current = cameFrom.get(current);
        path.add(current);
      }
    }
    Collections.reverse(path);
    return path;
  }

  @SyntheticMember
  public AStarNavigation() {
    super();
  }

  @SyntheticMember
  public AStarNavigation(final Agent agent) {
    super(agent);
  }
}
