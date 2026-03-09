package agents;

import events.MissionCompleted;
import events.StartMission;
import io.sarl.api.core.DefaultContextInteractions;
import io.sarl.api.core.Initialize;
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
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;
import mappa.Cell;
import mappa.CityMap;
import mappa.TerrainType;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;

@SarlSpecification("0.15")
@SarlElementType(19)
@XbaseGenerated
@SuppressWarnings("all")
public class CoordinatorAgent extends Agent {
  private CityMap myMap;

  private HashMap<String, LinkedList<StartMission>> missionQueues = new HashMap<String, LinkedList<StartMission>>();

  private ArrayList<DroneInfo> dronesList = new ArrayList<DroneInfo>();

  private ArrayList<PackageInfo> packagesList = new ArrayList<PackageInfo>();

  private void $behaviorUnit$Initialize$0(final Initialize occurrence) {
    Object _get = occurrence.parameters[0];
    this.myMap = ((CityMap) _get);
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("Avvio CoordinatorAgent con Logistica Multi-Step (File Esterni)...");
    this.initFleetAndCargo();
    this.testJSHOP2();
  }

  protected boolean initFleetAndCargo() {
    boolean _xblockexpression = false;
    {
      DroneInfo _droneInfo = new DroneInfo("Alpha", 10, 0);
      this.dronesList.add(_droneInfo);
      DroneInfo _droneInfo_1 = new DroneInfo("Drone", 0, 0);
      this.dronesList.add(_droneInfo_1);
      PackageInfo _packageInfo = new PackageInfo("kit_emergenza_0", 0, 20, 0, 30, false);
      this.packagesList.add(_packageInfo);
      PackageInfo _packageInfo_1 = new PackageInfo("kit_emergenza_1", 10, 10, 40, 10, false);
      this.packagesList.add(_packageInfo_1);
      PackageInfo _packageInfo_2 = new PackageInfo("kit_emergenza_2", 20, 20, 30, 30, false);
      this.packagesList.add(_packageInfo_2);
      PackageInfo _packageInfo_3 = new PackageInfo("pacco_standard_1", 5, 5, 15, 20, true);
      this.packagesList.add(_packageInfo_3);
      PackageInfo _packageInfo_4 = new PackageInfo("pacco_standard_2", 2, 2, 10, 15, true);
      _xblockexpression = this.packagesList.add(_packageInfo_4);
    }
    return _xblockexpression;
  }

  protected String generateProblemText() {
    final StringBuilder sb = new StringBuilder();
    sb.append("(defproblem problem1 drone_domain\n");
    sb.append("    (\n");
    for (final DroneInfo drone : this.dronesList) {
      {
        sb.append("        (available ").append(drone.name).append(") ");
        sb.append("(at ").append(drone.name).append(" ").append(drone.startX).append(".0 ").append(drone.startY).append(".0) ");
        sb.append("(load ").append(drone.name).append(" 0.0)\n");
      }
    }
    for (final PackageInfo pacco : this.packagesList) {
      sb.append("        (pacco_at ").append(pacco.name).append(" ").append(pacco.startX).append(".0 ").append(
        pacco.startY).append(".0)\n");
    }
    sb.append("    )\n");
    sb.append("    (:unordered\n");
    for (final PackageInfo pacco_1 : this.packagesList) {
      sb.append("        (assign_mission ").append(pacco_1.name).append(" ").append(pacco_1.destX).append(".0 ").append(pacco_1.destY).append(".0 ").append(pacco_1.isEthical).append(")\n");
    }
    sb.append("    )\n");
    sb.append(")\n");
    return sb.toString();
  }

  protected void testJSHOP2() {
    final File envDir = new File("src/main/resources/jshop");
    final String problemText = this.generateProblemText();
    try {
      Files.write(Paths.get(envDir.getAbsolutePath(), "drone_problem"), 
        problemText.getBytes(StandardCharsets.UTF_8));
      final String cp = ".;../../../../JSHOP2.jar;../../../../antlr.jar";
      final String out1 = this.eseguiComando(new String[] { "java", "-cp", cp, "JSHOP2.InternalDomain", "drone_domain" }, envDir);
      boolean _contains = out1.contains("ERRORE");
      if (_contains) {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.error(("Errore Dominio:\n" + out1));
      }
      final String out2 = this.eseguiComando(new String[] { "java", "-cp", cp, "JSHOP2.InternalDomain", "-r1", "drone_problem" }, envDir);
      boolean _contains_1 = out2.contains("ERRORE");
      if (_contains_1) {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.error(("Errore Problema:\n" + out2));
        return;
      }
      final String out3 = this.eseguiComando(
        new String[] { "javac", "-cp", cp, "drone_domain.java", "problem1.java", "Runner.java", "Math_Distance.java" }, envDir);
      boolean _contains_2 = out3.contains("ERRORE");
      if (_contains_2) {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2.error(("Errore Compilazione javac:\n" + out3));
        return;
      }
      final String planOutput = this.eseguiComando(new String[] { "java", "-cp", cp, "Runner" }, envDir);
      boolean _contains_3 = planOutput.contains("ERRORE");
      if (_contains_3) {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3.error(("Errore Esecuzione JSHOP2:\n" + planOutput));
        return;
      }
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4.info((("\n\n>>> PIANO ESTRATTO DA JSHOP2 <<<\n" + planOutput) + "\n>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>\n"));
      this.parseAndDispatchPlans(planOutput);
    } catch (final Throwable _t) {
      if (_t instanceof Exception) {
        final Exception e = (Exception)_t;
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        String _message = e.getMessage();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5.error(("Errore critico: " + _message));
      } else {
        throw Exceptions.sneakyThrow(_t);
      }
    }
  }

  protected void parseAndDispatchPlans(final String planOutput) {
    final String[] lines = planOutput.split("\n");
    for (final String line : lines) {
      {
        final String trimLine = line.trim();
        boolean _startsWith = trimLine.startsWith("(!vola");
        if (_startsWith) {
          final String cleanLine = trimLine.replace("(!vola ", "").replace(")", "");
          final String[] parts = cleanLine.split(" ");
          final String droneName = StringExtensions.toFirstUpper(parts[0]);
          final int destX = Double.valueOf(Double.parseDouble(parts[1])).intValue();
          final int destY = Double.valueOf(Double.parseDouble(parts[2])).intValue();
          final boolean isEthical = Boolean.parseBoolean(parts[3]);
          final Cell targetCell = new Cell(destX, destY, TerrainType.STRADA);
          final StartMission mission = new StartMission(droneName, targetCell, isEthical);
          boolean _containsKey = this.missionQueues.containsKey(droneName);
          if ((!_containsKey)) {
            LinkedList<StartMission> _linkedList = new LinkedList<StartMission>();
            this.missionQueues.put(droneName, _linkedList);
          }
          this.missionQueues.get(droneName).add(mission);
        } else {
          if ((trimLine.startsWith("(!pickup") || trimLine.startsWith("(!drop"))) {
            Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
            _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("    LOGISTICA HTN -> " + trimLine));
          }
        }
      }
    }
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("Smistamento completato. Avvio dei droni verso i magazzini...");
    this.startFirstMissions();
  }

  protected void startFirstMissions() {
    Set<String> _keySet = this.missionQueues.keySet();
    for (final String droneName : _keySet) {
      {
        final LinkedList<StartMission> queue = this.missionQueues.get(droneName);
        boolean _isEmpty = queue.isEmpty();
        if ((!_isEmpty)) {
          final StartMission firstMission = queue.poll();
          Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
          int _x = firstMission.destination.getX();
          int _y = firstMission.destination.getY();
          _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(
            ((((("COORDINATORE: Invio ordine di volo a " + droneName) + " verso ") + Integer.valueOf(_x)) + ",") + Integer.valueOf(_y)));
          final Cell endDrone = this.myMap.getCell(firstMission.destination.getX(), firstMission.destination.getY());
          DefaultContextInteractions _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER();
          StartMission _startMission = new StartMission(droneName, endDrone, firstMission.isEthicalMission);
          _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER.emit(_startMission);
        }
      }
    }
  }

  private void $behaviorUnit$MissionCompleted$1(final MissionCompleted occurrence) {
    final String droneName = occurrence.droneName;
    boolean _containsKey = this.missionQueues.containsKey(droneName);
    if (_containsKey) {
      final LinkedList<StartMission> queue = this.missionQueues.get(droneName);
      boolean _isEmpty = queue.isEmpty();
      if ((!_isEmpty)) {
        final StartMission nextMission = queue.poll();
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        int _x = nextMission.destination.getX();
        int _y = nextMission.destination.getY();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(((((("COORDINATORE: Tappa completata da " + droneName) + ". Invio coordinate successive: ") + Integer.valueOf(_x)) + ",") + Integer.valueOf(_y)));
        final Cell endDrone = this.myMap.getCell(nextMission.destination.getX(), nextMission.destination.getY());
        DefaultContextInteractions _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER();
        StartMission _startMission = new StartMission(droneName, endDrone, nextMission.isEthicalMission);
        _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER.emit(_startMission);
      } else {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info((("COORDINATORE: " + droneName) + " ha completato tutte le consegne! Rientro in attesa."));
      }
    }
  }

  protected String eseguiComando(final String[] comando, final File workingDir) {
    try {
      final Process process = Runtime.getRuntime().exec(comando, null, workingDir);
      InputStream _inputStream = process.getInputStream();
      InputStreamReader _inputStreamReader = new InputStreamReader(_inputStream);
      final BufferedReader reader = new BufferedReader(_inputStreamReader);
      InputStream _errorStream = process.getErrorStream();
      InputStreamReader _inputStreamReader_1 = new InputStreamReader(_errorStream);
      final BufferedReader errorReader = new BufferedReader(_inputStreamReader_1);
      String line = "";
      final StringBuilder output = new StringBuilder();
      while (((line = reader.readLine()) != null)) {
        output.append(line).append("\n");
      }
      while (((line = errorReader.readLine()) != null)) {
        output.append("ERRORE: ").append(line).append("\n");
      }
      process.waitFor();
      return output.toString();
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

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$MissionCompleted(final MissionCompleted occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$MissionCompleted$1(occurrence));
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
    toBeFilled.add(MissionCompleted.class);
    toBeFilled.add(Initialize.class);
  }

  @SyntheticMember
  @Override
  public boolean $isSupportedEvent(final Class<? extends Event> event) {
    if (MissionCompleted.class.isAssignableFrom(event)) {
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
    if (MissionCompleted.class.equals(eventType)) {
      final var occurrence = (MissionCompleted) event;
      $guardEvaluator$MissionCompleted(occurrence, callbacks);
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
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    return result;
  }

  @SyntheticMember
  public CoordinatorAgent(final UUID parentID, final UUID agentID) {
    super(parentID, agentID);
  }

  @SyntheticMember
  @Inject
  public CoordinatorAgent(final UUID parentID, final UUID agentID, final DynamicSkillProvider skillProvider) {
    super(parentID, agentID, skillProvider);
  }
}
