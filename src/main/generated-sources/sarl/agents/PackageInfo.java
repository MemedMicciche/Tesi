package agents;

import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import java.util.Objects;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;

@SarlSpecification("0.15")
@SarlElementType(10)
@XbaseGenerated
@SuppressWarnings("all")
public class PackageInfo {
  public String name;

  public int startX;

  public int startY;

  public int destX;

  public int destY;

  public boolean isEthical;

  public PackageInfo(final String name, final int startX, final int startY, final int destX, final int destY, final boolean isEthical) {
    this.name = name;
    this.startX = startX;
    this.startY = startY;
    this.destX = destX;
    this.destY = destY;
    this.isEthical = isEthical;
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
    PackageInfo other = (PackageInfo) obj;
    if (!Objects.equals(this.name, other.name))
      return false;
    if (other.startX != this.startX)
      return false;
    if (other.startY != this.startY)
      return false;
    if (other.destX != this.destX)
      return false;
    if (other.destY != this.destY)
      return false;
    if (other.isEthical != this.isEthical)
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
    result = prime * result + Integer.hashCode(this.startX);
    result = prime * result + Integer.hashCode(this.startY);
    result = prime * result + Integer.hashCode(this.destX);
    result = prime * result + Integer.hashCode(this.destY);
    result = prime * result + Boolean.hashCode(this.isEthical);
    return result;
  }
}
