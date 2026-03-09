package agents;

import events.MissionCompleted;
import events.StartMission;
import gui.SmartCityGui;
import io.sarl.api.core.DefaultContextInteractions;
import io.sarl.api.core.Initialize;
import io.sarl.api.core.Lifecycle;
import io.sarl.api.core.Logging;
import io.sarl.lang.core.Agent;
import io.sarl.lang.core.AtomicSkillReference;
import io.sarl.lang.core.DynamicSkillProvider;
import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.ImportedCapacityFeature;
import io.sarl.lang.core.annotation.PerceptGuardEvaluator;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import jakarta.inject.Inject;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import mappa.Cell;
import mappa.CityMap;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;
import skills.AStarNavigation;
import skills.PathFinding;

@SarlSpecification("0.15")
@SarlElementType(19)
@XbaseGenerated
@SuppressWarnings("all")
public class DroneAgent extends Agent {
  private String name;

  private CityMap myMap;

  private Cell currentPos;

  private void $behaviorUnit$Initialize$0(final Initialize occurrence) {
    int _size = ((List<Object>)Conversions.doWrapArray(occurrence.parameters)).size();
    if ((_size >= 3)) {
      Object _get = occurrence.parameters[0];
      this.myMap = ((CityMap) _get);
      Object _get_1 = occurrence.parameters[1];
      this.currentPos = ((Cell) _get_1);
      Object _get_2 = occurrence.parameters[2];
      this.name = (_get_2 == null ? null : _get_2.toString());
    }
    AStarNavigation _aStarNavigation = new AStarNavigation();
    this.<AStarNavigation>setSkill(_aStarNavigation);
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    int _x = this.currentPos.getX();
    int _y = this.currentPos.getY();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info((((((("Drone " + this.name) + " pronto a [") + Integer.valueOf(_x)) + ",") + Integer.valueOf(_y)) + "]"));
  }

  private void $behaviorUnit$StartMission$1(final StartMission occurrence) {
    boolean _notEquals = (!Objects.equals(occurrence.droneName, this.name));
    if (_notEquals) {
      return;
    }
    final Cell dest = occurrence.destination;
    final boolean ethical = occurrence.isEthicalMission;
    String _xifexpression = null;
    if (ethical) {
      _xifexpression = "Standard (Etica)";
    } else {
      _xifexpression = "EMERGENZA (Non Etica)";
    }
    final String typeStr = _xifexpression;
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    int _x = dest.getX();
    int _y = dest.getY();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info((((((("Nuova missione " + typeStr) + " -> Destinazione: [") + Integer.valueOf(_x)) + ",") + Integer.valueOf(_y)) + "]"));
    this.moveSafelyTo(dest, ethical);
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info("Missione Completata. In attesa di nuovi ordini.");
    DefaultContextInteractions _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER();
    MissionCompleted _missionCompleted = new MissionCompleted(this.name);
    _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER.emit(_missionCompleted);
  }

  protected void moveSafelyTo(final Cell target, final boolean ethical) {
    boolean arrived = false;
    while ((!arrived)) {
      {
        PathFinding _$CAPACITY_USE$SKILLS_PATHFINDING$CALLER = this.$CAPACITY_USE$SKILLS_PATHFINDING$CALLER();
        final List<Cell> path = _$CAPACITY_USE$SKILLS_PATHFINDING$CALLER.computePath(this.currentPos, target, this.myMap, ethical);
        boolean _isEmpty = path.isEmpty();
        if (_isEmpty) {
          Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
          _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.error("ERRORE CRITICO: Non esiste un percorso per la destinazione!");
          return;
        }
        final boolean success = this.animateMovement(path, target);
        if (success) {
          arrived = true;
        } else {
          Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
          _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info("!!! OSTACOLO RILEVATO !!! Ricalcolo percorso...");
        }
      }
    }
  }

  protected boolean animateMovement(final List<Cell> path, final Cell finalDest) {
    try {
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      int _size = path.size();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info((("Avvio movimento su percorso di " + Integer.valueOf(_size)) + " celle."));
      int stepNum = 1;
      for (final Cell step : path) {
        {
          if (((step.getX() == this.currentPos.getX()) && (step.getY() == this.currentPos.getY()))) {
            continue;
          }
          final Cell targetCell = this.myMap.getCell(step.getX(), step.getY());
          boolean _isTemporaryBlocked = targetCell.isTemporaryBlocked();
          if (_isTemporaryBlocked) {
            Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
            int _x = step.getX();
            int _y = step.getY();
            _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.error((((("⚠ OSTACOLO RILEVATO in [" + Integer.valueOf(_x)) + ",") + Integer.valueOf(_y)) + "] prima del movimento!"));
            return false;
          }
          Thread.sleep(1000);
          boolean _isTemporaryBlocked_1 = targetCell.isTemporaryBlocked();
          if (_isTemporaryBlocked_1) {
            Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
            int _x_1 = step.getX();
            int _y_1 = step.getY();
            _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2.error((((("\ud83d\uded1 FRENATA D\'EMERGENZA! Un ostacolo ha occupato [" + Integer.valueOf(_x_1)) + ",") + Integer.valueOf(_y_1)) + 
              "] all\'ultimo secondo!"));
            return false;
          }
          this.currentPos = targetCell;
          SmartCityGui.updateDrone(this.name, this.currentPos.getX(), this.currentPos.getY());
          String marker = "";
          int _id = targetCell.getType().getId();
          if ((_id == 2)) {
            marker = " [PRIVACY]";
          }
          Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
          int _x_2 = step.getX();
          int _y_2 = step.getY();
          _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3.info(((((((this.name + " -> Pos: [") + Integer.valueOf(_x_2)) + ", ") + Integer.valueOf(_y_2)) + "]") + marker));
          stepNum++;
        }
      }
      return true;
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Extension
  @ImportedCapacityFeature(Logging.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_LOGGING;

  @SyntheticMember
  @Pure
  private Logging $CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING == null || this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING = $getSkill(Logging.class);
    }
    return $castSkill(Logging.class, this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING);
  }

  @Extension
  @ImportedCapacityFeature(Lifecycle.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE;

  @SyntheticMember
  @Pure
  private Lifecycle $CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE == null || this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE = $getSkill(Lifecycle.class);
    }
    return $castSkill(Lifecycle.class, this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE);
  }

  @Extension
  @ImportedCapacityFeature(DefaultContextInteractions.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS;

  @SyntheticMember
  @Pure
  private DefaultContextInteractions $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS == null || this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS = $getSkill(DefaultContextInteractions.class);
    }
    return $castSkill(DefaultContextInteractions.class, this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS);
  }

  @Extension
  @ImportedCapacityFeature(PathFinding.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$SKILLS_PATHFINDING;

  @SyntheticMember
  @Pure
  private PathFinding $CAPACITY_USE$SKILLS_PATHFINDING$CALLER() {
    if (this.$CAPACITY_USE$SKILLS_PATHFINDING == null || this.$CAPACITY_USE$SKILLS_PATHFINDING.get() == null) {
      this.$CAPACITY_USE$SKILLS_PATHFINDING = $getSkill(PathFinding.class);
    }
    return $castSkill(PathFinding.class, this.$CAPACITY_USE$SKILLS_PATHFINDING);
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$StartMission(final StartMission occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$StartMission$1(occurrence));
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$Initialize(final Initialize occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$Initialize$0(occurrence));
  }

  @SyntheticMember
  @Override
  public void $getSupportedEvents(final Set<Class<? extends Event>> toBeFilled) {
    super.$getSupportedEvents(toBeFilled);
    toBeFilled.add(StartMission.class);
    toBeFilled.add(Initialize.class);
  }

  @SyntheticMember
  @Override
  public boolean $isSupportedEvent(final Class<? extends Event> event) {
    if (StartMission.class.isAssignableFrom(event)) {
      return true;
    }
    if (Initialize.class.isAssignableFrom(event)) {
      return true;
    }
    return false;
  }

  @SyntheticMember
  @Override
  public void $evaluateBehaviorGuards(final Class<?> eventType, final Object event, final Collection<Runnable> callbacks) {
    assert eventType != null;
    assert event != null;
    super.$evaluateBehaviorGuards(eventType, event, callbacks);
    if (StartMission.class.equals(eventType)) {
      final var occurrence = (StartMission) event;
      $guardEvaluator$StartMission(occurrence, callbacks);
    }
    if (Initialize.class.equals(eventType)) {
      final var occurrence = (Initialize) event;
      $guardEvaluator$Initialize(occurrence, callbacks);
    }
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
    DroneAgent other = (DroneAgent) obj;
    if (!Objects.equals(this.name, other.name))
      return false;
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    final int prime = 31;
    result = prime * result + Objects.hashCode(this.name);
    return result;
  }

  @SyntheticMember
  public DroneAgent(final UUID parentID, final UUID agentID) {
    super(parentID, agentID);
  }

  @SyntheticMember
  @Inject
  public DroneAgent(final UUID parentID, final UUID agentID, final DynamicSkillProvider skillProvider) {
    super(parentID, agentID, skillProvider);
  }
}
