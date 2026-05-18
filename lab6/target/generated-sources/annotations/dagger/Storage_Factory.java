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
public final class Storage_Factory implements Factory<Storage> {
  @Override
  public Storage get() {
    return newInstance();
  }

  public static Storage_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static Storage newInstance() {
    return new Storage();
  }

  private static final class InstanceHolder {
    private static final Storage_Factory INSTANCE = new Storage_Factory();
  }
}
