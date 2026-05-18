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
public final class Motherboard_Factory implements Factory<Motherboard> {
  private final Provider<Processor> processorProvider;

  private final Provider<RAM> ramProvider;

  public Motherboard_Factory(Provider<Processor> processorProvider, Provider<RAM> ramProvider) {
    this.processorProvider = processorProvider;
    this.ramProvider = ramProvider;
  }

  @Override
  public Motherboard get() {
    return newInstance(processorProvider.get(), ramProvider.get());
  }

  public static Motherboard_Factory create(Provider<Processor> processorProvider,
      Provider<RAM> ramProvider) {
    return new Motherboard_Factory(processorProvider, ramProvider);
  }

  public static Motherboard newInstance(Processor processor, RAM ram) {
    return new Motherboard(processor, ram);
  }
}
