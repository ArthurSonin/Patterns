package dagger;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class PowerSupply_Factory implements Factory<PowerSupply> {
  @Override
  public PowerSupply get() {
    return newInstance();
  }

  public static PowerSupply_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PowerSupply newInstance() {
    return new PowerSupply();
  }

  private static final class InstanceHolder {
    private static final PowerSupply_Factory INSTANCE = new PowerSupply_Factory();
  }
}
