package dagger;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class Processor_Factory implements Factory<Processor> {
  private final Provider<Cooler> coolerProvider;

  public Processor_Factory(Provider<Cooler> coolerProvider) {
    this.coolerProvider = coolerProvider;
  }

  @Override
  public Processor get() {
    return newInstance(coolerProvider.get());
  }

  public static Processor_Factory create(Provider<Cooler> coolerProvider) {
    return new Processor_Factory(coolerProvider);
  }

  public static Processor newInstance(Cooler cooler) {
    return new Processor(cooler);
  }
}
