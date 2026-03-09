package events;

import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import java.util.Objects;
import mappa.Cell;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;

@SarlSpecification("0.15")
@SarlElementType(15)
@XbaseGenerated
@SuppressWarnings("all")
public class StartMission extends Event {
  public final String droneName;

  public final Cell destination;

  public final boolean isEthicalMission;

  public StartMission(final String name, final Cell dest, final boolean ethical) {
    this.droneName = name;
    this.destination = dest;
    this.isEthicalMission = ethical;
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
    StartMission other = (StartMission) obj;
    if (!Objects.equals(this.droneName, other.droneName))
      return false;
    if (other.isEthicalMission != this.isEthicalMission)
      return false;
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    final int prime = 31;
    result = prime * result + Objects.hashCode(this.droneName);
    result = prime * result + Boolean.hashCode(this.isEthicalMission);
    return result;
  }

  /**
   * Returns a String representation of the StartMission event's attributes only.
   */
  @SyntheticMember
  @Pure
  protected void toString(final ToStringBuilder builder) {
    super.toString(builder);
    builder.add("droneName", this.droneName);
    builder.add("destination", this.destination);
    builder.add("isEthicalMission", this.isEthicalMission);
  }

  @SyntheticMember
  private static final long serialVersionUID = 1780357876L;
}
