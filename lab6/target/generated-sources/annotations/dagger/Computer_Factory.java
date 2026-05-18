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
public final class Computer_Factory implements Factory<Computer> {
  private final Provider<Motherboard> motherboardProvider;

  private final Provider<Storage> storageProvider;

  private final Provider<PowerSupply> powerSupplyProvider;

  public Computer_Factory(Provider<Motherboard> motherboardProvider,
      Provider<Storage> storageProvider, Provider<PowerSupply> powerSupplyProvider) {
    this.motherboardProvider = motherboardProvider;
    this.storageProvider = storageProvider;
    this.powerSupplyProvider = powerSupplyProvider;
  }

  @Override
  public Computer get() {
    return newInstance(motherboardProvider.get(), storageProvider.get(), powerSupplyProvider.get());
  }

  public static Computer_Factory create(Provider<Motherboard> motherboardProvider,
      Provider<Storage> storageProvider, Provider<PowerSupply> powerSupplyProvider) {
    return new Computer_Factory(motherboardProvider, storageProvider, powerSupplyProvider);
  }

  public static Computer newInstance(Motherboard motherboard, Storage storage,
      PowerSupply powerSupply) {
    return new Computer(motherboard, storage, powerSupply);
  }
}
