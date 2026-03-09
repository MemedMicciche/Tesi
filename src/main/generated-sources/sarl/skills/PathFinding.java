package skills;

import io.sarl.lang.core.AgentTrait;
import io.sarl.lang.core.Capacity;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import java.util.List;
import mappa.Cell;
import mappa.CityMap;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;

@FunctionalInterface
@SarlSpecification("0.15")
@SarlElementType(20)
@XbaseGenerated
@SuppressWarnings("all")
public interface PathFinding extends Capacity {
  List<Cell> computePath(final Cell start, final Cell target, final CityMap map, final boolean isEthical);

  /**
   * @ExcludeFromApidoc
   */
  class ContextAwareCapacityWrapper<C extends PathFinding> extends Capacity.ContextAwareCapacityWrapper<C> implements PathFinding {
    public ContextAwareCapacityWrapper(final C capacity, final AgentTrait caller) {
      super(capacity, caller);
    }

    public List<Cell> computePath(final Cell start, final Cell target, final CityMap map, final boolean isEthical) {
      try {
        ensureCallerInLocalThread();
        return this.capacity.computePath(start, target, map, isEthical);
      } finally {
        resetCallerInLocalThread();
      }
    }
  }
}
