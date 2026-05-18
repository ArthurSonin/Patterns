package dagger;

import dagger.internal.DaggerGenerated;
import javax.annotation.processing.Generated;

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
public final class DaggerComputerComponent {
  private DaggerComputerComponent() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static ComputerComponent create() {
    return new Builder().build();
  }

  public static final class Builder {
    private Builder() {
    }

    public ComputerComponent build() {
      return new ComputerComponentImpl();
    }
  }

  private static final class ComputerComponentImpl implements ComputerComponent {
    private final ComputerComponentImpl computerComponentImpl = this;

    private ComputerComponentImpl() {


    }

    private Processor processor() {
      return new Processor(new Cooler());
    }

    private Motherboard motherboard() {
      return new Motherboard(processor(), new RAM());
    }

    @Override
    public Computer getComputer() {
      return new Computer(motherboard(), new Storage(), new PowerSupply());
    }
  }
}
