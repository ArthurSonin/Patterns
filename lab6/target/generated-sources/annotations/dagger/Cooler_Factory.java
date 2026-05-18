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
public final class Cooler_Factory implements Factory<Cooler> {
  @Override
  public Cooler get() {
    return newInstance();
  }

  public static Cooler_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static Cooler newInstance() {
    return new Cooler();
  }

  private static final class InstanceHolder {
    private static final Cooler_Factory INSTANCE = new Cooler_Factory();
  }
}
