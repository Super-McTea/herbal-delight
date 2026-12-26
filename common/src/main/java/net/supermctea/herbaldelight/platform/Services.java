package net.supermctea.herbaldelight.platform;

import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.services.IPlatformHelper;
import net.supermctea.herbaldelight.platform.services.IRegistryHelper;

import java.util.ServiceLoader;

public class Services {
    // Services
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);
    public static final IRegistryHelper REGISTRY = load(IRegistryHelper.class);

    // Not Services
    public static <T> T load(Class<T> clazz) {

        final T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Constants.LOG.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}