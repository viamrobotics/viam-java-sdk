package com.viam.sdk.core.resource;

import com.viam.common.v1.Common;
import com.viam.common.v1.Common.ResourceName;
import com.viam.component.base.v1.BaseServiceGrpc;
import com.viam.component.arm.v1.ArmServiceGrpc;
import com.viam.component.audioin.v1.AudioInServiceGrpc;
import com.viam.component.board.v1.BoardServiceGrpc;
import com.viam.component.button.v1.ButtonServiceGrpc;
import com.viam.component.camera.v1.CameraServiceGrpc;
import com.viam.component.encoder.v1.EncoderServiceGrpc;
import com.viam.component.gantry.v1.GantryServiceGrpc;
import com.viam.component.generic.v1.GenericServiceGrpc;
import com.viam.component.gripper.v1.GripperServiceGrpc;
import com.viam.component.motor.v1.MotorServiceGrpc;
import com.viam.component.movementsensor.v1.MovementSensorServiceGrpc;
import com.viam.component.powersensor.v1.PowerSensorServiceGrpc;
import com.viam.component.sensor.v1.SensorServiceGrpc;
import com.viam.component.v1.PoseTrackerServiceGrpc;
import com.viam.component.nswitch.v1.SwitchServiceGrpc;
import com.viam.sdk.core.component.base.*;
import com.viam.sdk.core.component.button.*;
import com.viam.sdk.core.component.arm.*;
import com.viam.component.servo.v1.ServoServiceGrpc;
import com.viam.sdk.core.component.audioin.*;
import com.viam.sdk.core.component.board.Board;
import com.viam.sdk.core.component.board.BoardApi;
import com.viam.sdk.core.component.board.BoardRPCClient;
import com.viam.sdk.core.component.board.BoardRPCService;
import com.viam.sdk.core.component.camera.Camera;
import com.viam.sdk.core.component.camera.CameraApi;
import com.viam.sdk.core.component.camera.CameraRPCClient;
import com.viam.sdk.core.component.camera.CameraRPCService;
import com.viam.sdk.core.component.encoder.*;
import com.viam.sdk.core.component.gantry.Gantry;
import com.viam.sdk.core.component.gantry.GantryApi;
import com.viam.sdk.core.component.gantry.GantryRPCClient;
import com.viam.sdk.core.component.gantry.GantryRPCService;
import com.viam.sdk.core.component.generic.Generic;
import com.viam.sdk.core.component.generic.GenericApi;
import com.viam.sdk.core.component.generic.GenericRPCClient;
import com.viam.sdk.core.component.generic.GenericRPCService;
import com.viam.sdk.core.component.gripper.Gripper;
import com.viam.sdk.core.component.gripper.GripperApi;
import com.viam.sdk.core.component.gripper.GripperRPCClient;
import com.viam.sdk.core.component.gripper.GripperRPCService;
import com.viam.sdk.core.component.motor.Motor;
import com.viam.sdk.core.component.motor.MotorApi;
import com.viam.sdk.core.component.motor.MotorRPCClient;
import com.viam.sdk.core.component.motor.MotorRPCService;
import com.viam.sdk.core.component.movementsensor.MovementSensor;
import com.viam.sdk.core.component.movementsensor.MovementSensorApi;
import com.viam.sdk.core.component.movementsensor.MovementSensorRPCClient;
import com.viam.sdk.core.component.movementsensor.MovementSensorRPCService;
import com.viam.sdk.core.component.posetracker.*;
import com.viam.sdk.core.component.powersensor.PowerSensor;
import com.viam.sdk.core.component.powersensor.PowerSensorApi;
import com.viam.sdk.core.component.powersensor.PowerSensorRPCClient;
import com.viam.sdk.core.component.powersensor.PowerSensorRPCService;
import com.viam.sdk.core.component.sensor.Sensor;
import com.viam.sdk.core.component.sensor.SensorApi;
import com.viam.sdk.core.component.sensor.SensorRPCClient;
import com.viam.sdk.core.component.sensor.SensorRPCService;
import com.viam.sdk.core.component.servo.Servo;
import com.viam.sdk.core.component.servo.ServoApi;
import com.viam.sdk.core.component.servo.ServoRPCClient;
import com.viam.sdk.core.component.servo.ServoRPCService;
import com.viam.sdk.core.component.nswitch.*;
import com.viam.sdk.core.exception.DuplicateResourceException;
import com.viam.sdk.core.exception.ResourceNotFoundException;
import com.viam.sdk.core.service.datamanager.DataManager;
import com.viam.sdk.core.service.datamanager.DataManagerRPCClient;
import com.viam.sdk.core.service.sensors.Sensors;
import com.viam.sdk.core.service.sensors.SensorsRPCClient;
import com.viam.service.datamanager.v1.DataManagerServiceGrpc;
import com.viam.service.sensors.v1.SensorsServiceGrpc;

import java.io.Closeable;
import java.util.*;
import java.util.logging.Logger;

/**
 * Manager containing all resources registered to this server.
 */
public class ResourceManager implements Closeable {

    private static final Logger LOGGER = Logger.getLogger(ResourceManager.class.getName());

    static {
        // register well-known subtypes
        // COMPONENTS
        Registry.registerSubtype(new ResourceRegistration<>(
                Arm.SUBTYPE,
                ArmServiceGrpc.SERVICE_NAME,
                ArmApi.class,
                ArmRPCService::new,
                ArmRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                AudioIn.SUBTYPE,
                AudioInServiceGrpc.SERVICE_NAME,
                AudioInApi.class,
                AudioInRPCService::new,
                AudioInRPCClient::new
         ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Base.SUBTYPE,
                BaseServiceGrpc.SERVICE_NAME,
                BaseApi.class,
                BaseRPCService::new,
                BaseRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Board.SUBTYPE,
                BoardServiceGrpc.SERVICE_NAME,
                BoardApi.class,
                BoardRPCService::new,
                BoardRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Button.SUBTYPE,
                ButtonServiceGrpc.SERVICE_NAME,
                ButtonApi.class,
                ButtonRPCService::new,
                ButtonRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Camera.SUBTYPE,
                CameraServiceGrpc.SERVICE_NAME,
                CameraApi.class,
                CameraRPCService::new,
                CameraRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Encoder.SUBTYPE,
                EncoderServiceGrpc.SERVICE_NAME,
                EncoderApi.class,
                EncoderRPCService::new,
                EncoderRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Gantry.SUBTYPE,
                GantryServiceGrpc.SERVICE_NAME,
                GantryApi.class,
                GantryRPCService::new,
                GantryRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Generic.SUBTYPE,
                GenericServiceGrpc.SERVICE_NAME,
                GenericApi.class,
                GenericRPCService::new,
                GenericRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Gripper.SUBTYPE,
                GripperServiceGrpc.SERVICE_NAME,
                GripperApi.class,
                GripperRPCService::new,
                GripperRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Motor.SUBTYPE,
                MotorServiceGrpc.SERVICE_NAME,
                MotorApi.class,
                MotorRPCService::new,
                MotorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                MovementSensor.SUBTYPE,
                MovementSensorServiceGrpc.SERVICE_NAME,
                MovementSensorApi.class,
                MovementSensorRPCService::new,
                MovementSensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                PoseTracker.SUBTYPE,
                PoseTrackerServiceGrpc.SERVICE_NAME,
                PoseTrackerApi.class,
                PoseTrackerRPCService::new,
                PoseTrackerRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                PowerSensor.SUBTYPE,
                PowerSensorServiceGrpc.SERVICE_NAME,
                PowerSensorApi.class,
                PowerSensorRPCService::new,
                PowerSensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Sensor.SUBTYPE,
                SensorServiceGrpc.SERVICE_NAME,
                SensorApi.class,
                SensorRPCService::new,
                SensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Servo.SUBTYPE,
                ServoServiceGrpc.SERVICE_NAME,
                ServoApi.class,
                ServoRPCService::new,
                ServoRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Switch.SUBTYPE,
                SwitchServiceGrpc.SERVICE_NAME,
                SwitchApi.class,
                SwitchRPCService::new,
                SwitchRPCClient::new
        ));

        // SERVICES
        Registry.registerSubtype(new ResourceRegistration<>(
                DataManager.SUBTYPE,
                DataManagerServiceGrpc.SERVICE_NAME,
                DataManager.class,
                DataManagerRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Sensors.SUBTYPE,
                SensorsServiceGrpc.SERVICE_NAME,
                Sensors.class,
                SensorsRPCClient::new
        ));
    }

    protected final Map<Common.ResourceName, Resource> resources;
    final Map<String, List<Common.ResourceName>> shortToLongName = new HashMap<>();

    /**
     * For each name a composite is stored under, the composite itself. A composite (a resource
     * serving several APIs) is stored as its per-API sub-resource under each per-API name, so that
     * each API's RPC service finds an object of its own type. This map ties those names back to the
     * one composite, so that removing any of them removes and closes the whole composite once.
     */
    private final Map<Common.ResourceName, CompositeResource> compositeByName = new HashMap<>();

    public ResourceManager(final List<Resource> resources) {
        this.resources = new HashMap<>();
        for (Resource resource : resources) {
            add(resource);
        }
    }

    /**
     * Adds a new resource with the manager. Resources may not have the same name. If a resource is
     * remote and the short name is unique, save a short name version.
     *
     * <p>A composite ({@link CompositeResource}) is added under one name per API it serves, each
     * holding that API's sub-resource. Either every name is added or, if any is invalid or taken,
     * none is.
     *
     * @param resource The resource to add
     */
    public synchronized void add(final Resource resource) throws DuplicateResourceException {
        if (resource instanceof CompositeResource) {
            addComposite((CompositeResource) resource);
            return;
        }

        Registry.lookupSubtype(resource.getSubtype());

        final Common.ResourceName name = resource.getName();
        if (resources.containsKey(name)) {
            throw new DuplicateResourceException(name);
        }

        indexShortName(name);
        resources.put(name, resource);
    }

    private void addComposite(final CompositeResource composite) {
        final String bareName = composite.getName().getName();
        final Map<Common.ResourceName, Resource> toAdd = new LinkedHashMap<>();

        // Check every API before adding anything.
        for (final Subtype api : composite.getApis()) {
            Registry.lookupSubtype(api);
            final Common.ResourceName name = Resource.named(api, bareName);
            if (resources.containsKey(name)) {
                throw new DuplicateResourceException(name);
            }
            final Resource sub = composite.resourceForApi(api).orElseThrow(() -> new IllegalArgumentException(
                    String.format("composite %s lists API %s but has no sub-resource for it", bareName, api)));
            toAdd.put(name, sub);
        }

        for (final Map.Entry<Common.ResourceName, Resource> entry : toAdd.entrySet()) {
            indexShortName(entry.getKey());
            resources.put(entry.getKey(), entry.getValue());
            compositeByName.put(entry.getKey(), composite);
        }
    }

    private void indexShortName(final Common.ResourceName name) {
        // Remote resources are named "remote:name".
        final String[] parts = name.getName().split(":");
        final String shortName = parts[parts.length - 1];

        final List<Common.ResourceName> longNames =
                shortToLongName.computeIfAbsent(shortName, k -> new ArrayList<>());
        if (!longNames.contains(name)) {
            longNames.add(name);
        }
    }

    /**
     * Return a resource from the manager. If a unique short name version is given, return a remote
     * resource with the name.
     *
     * <p>For a composite, this returns the sub-resource serving the API in the given name, e.g. the
     * camera part for {@code rdk:component:camera/dev}.
     *
     * @param name        The name of the resource
     * @param <ResourceT> The type of the resource
     * @return The resource
     */
    public synchronized <ResourceT> ResourceT getResource(Class<ResourceT> resourceClass,
                                                          Common.ResourceName name) {
        if (resources.containsKey(name)) {
            final Resource resourceRaw = resources.get(name);
            if (resourceClass.isAssignableFrom(resourceRaw.getClass())) {
                return resourceClass.cast(resourceRaw);
            }
            // The name is this resource's own. Do not go on to the short-name fallback, which
            // could return a different resource (a remote's) in its place.
            throw ResourceNotFoundException.wrongType(name.getSubtype(), name.getName(),
                    resourceRaw.getClass(), resourceClass);
        }
        // Fall back to the one resource of the same API with this short name, e.g. "myremote:dev".
        // Same API only, since a composite's other APIs share its name.
        final List<Common.ResourceName> matches = new ArrayList<>();
        for (final Common.ResourceName longName :
                shortToLongName.getOrDefault(name.getName(), Collections.emptyList())) {
            if (!longName.equals(name) && sameApi(longName, name) && resources.containsKey(longName)) {
                matches.add(longName);
            }
        }
        if (matches.size() == 1) {
            final Resource resourceRaw = resources.get(matches.get(0));
            if (resourceClass.isAssignableFrom(resourceRaw.getClass())) {
                return resourceClass.cast(resourceRaw);
            }
        }
        throw new ResourceNotFoundException(name.getSubtype(), name.getName());
    }

    /**
     * Get a resource by name alone, without naming its API. A name served under one API gives that
     * resource; a name served under several gives one composite covering all of them.
     *
     * @param name The name of the resource, e.g. {@code dev}
     * @return The resource
     * @see CompositeResource#namedFromProvider(Map, String)
     */
    public synchronized Resource getResourceByName(final String name) {
        final Resource found = CompositeResource.namedFromProvider(resources, name);
        // A composite added whole is already held as one object: return it rather than a new view.
        for (final Subtype api : CompositeResource.apisOf(found)) {
            final CompositeResource composite =
                    compositeByName.get(Resource.named(api, found.getName().getName()));
            if (composite != null) {
                return composite;
            }
        }
        return found;
    }

    private static boolean sameApi(final Common.ResourceName a, final Common.ResourceName b) {
        return a.getNamespace().equals(b.getNamespace())
                && a.getType().equals(b.getType())
                && a.getSubtype().equals(b.getSubtype());
    }

    /**
     * Get the whole resource a name belongs to. For a name of a composite this is the composite,
     * whichever of its APIs the name is for; for any other name it is the resource itself.
     *
     * <p>Use it to act on a resource as a whole (stop, reconfigure, remove). To call one API's
     * methods use {@link #getResource(Class, Common.ResourceName)}, which gives that API's
     * sub-resource.
     *
     * @param name The per-API name of the resource, e.g. {@code rdk:component:camera/dev}
     * @return The composite, or the ordinary resource
     */
    public synchronized Resource getHandle(final Common.ResourceName name) {
        final CompositeResource composite = compositeByName.get(name);
        return composite != null ? composite : getResource(Resource.class, name);
    }

    /**
     * Remove the resource with the specified ResourceName.
     *
     * <p>If the name belongs to a composite, every name of that composite is removed and the
     * composite is closed once.
     *
     * @param name The ResourceName of the resource
     */
    public synchronized void removeResource(final Common.ResourceName name) {
        if (!resources.containsKey(name)) {
            return;
        }
        // An ordinary resource is handled as a composite with one name: itself.
        final CompositeResource composite = compositeByName.get(name);
        final Resource resource = composite != null ? composite : resources.get(name);
        final List<Common.ResourceName> names = new ArrayList<>();
        if (composite == null) {
            names.add(name);
        } else {
            for (final Subtype api : composite.getApis()) {
                names.add(Resource.named(api, composite.getName().getName()));
            }
        }
        try {
            resource.close();
        } finally {
            for (final Common.ResourceName memberName : names) {
                compositeByName.remove(memberName);
                resources.remove(memberName);
                unindexShortName(memberName);
            }
        }
    }

    private void unindexShortName(final Common.ResourceName name) {
        for (final List<Common.ResourceName> longNames : shortToLongName.values()) {
            longNames.remove(name);
        }
    }

    public synchronized boolean isManaging(Common.ResourceName name) {
        return resources.containsKey(name);
    }

    public synchronized Set<ResourceName> resourceNames() {
        return new HashSet<>(resources.keySet());
    }

    /**
     * Close the resource manager by removing all resources. Please note that any errors will not
     * throw an exception. Errors will still be logged.
     */
    @Override
    public synchronized void close() {
        // Iterate over a copy: removing a resource (and all names of a composite) changes the map.
        for (Common.ResourceName name : new ArrayList<>(resources.keySet())) {
            if (!resources.containsKey(name)) {
                continue;
            }
            try {
                removeResource(name);
            } catch (final Throwable t) {
                LOGGER.severe(String.format("Error while closing %s: %s", name, t));
            }
        }
    }
}
