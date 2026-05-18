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
public final class RAM_Factory implements Factory<RAM> {
  @Override
  public RAM get() {
    return newInstance();
  }

  public static RAM_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static RAM newInstance() {
    return new RAM();
  }

  private static final class InstanceHolder {
    private static final RAM_Factory INSTANCE = new RAM_Factory();
  }
}
