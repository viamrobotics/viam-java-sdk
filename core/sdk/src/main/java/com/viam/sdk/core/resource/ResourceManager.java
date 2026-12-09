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
import com.viam.sdk.core.component.board.BoardRPCClient;
import com.viam.sdk.core.component.board.BoardRPCService;
import com.viam.sdk.core.component.camera.Camera;
import com.viam.sdk.core.component.camera.CameraRPCClient;
import com.viam.sdk.core.component.camera.CameraRPCService;
import com.viam.sdk.core.component.encoder.*;
import com.viam.sdk.core.component.gantry.Gantry;
import com.viam.sdk.core.component.gantry.GantryRPCClient;
import com.viam.sdk.core.component.gantry.GantryRPCService;
import com.viam.sdk.core.component.generic.Generic;
import com.viam.sdk.core.component.generic.GenericRPCClient;
import com.viam.sdk.core.component.generic.GenericRPCService;
import com.viam.sdk.core.component.gripper.Gripper;
import com.viam.sdk.core.component.gripper.GripperRPCClient;
import com.viam.sdk.core.component.gripper.GripperRPCService;
import com.viam.sdk.core.component.motor.Motor;
import com.viam.sdk.core.component.motor.MotorRPCClient;
import com.viam.sdk.core.component.motor.MotorRPCService;
import com.viam.sdk.core.component.movementsensor.MovementSensor;
import com.viam.sdk.core.component.movementsensor.MovementSensorRPCClient;
import com.viam.sdk.core.component.movementsensor.MovementSensorRPCService;
import com.viam.sdk.core.component.posetracker.*;
import com.viam.sdk.core.component.powersensor.PowerSensor;
import com.viam.sdk.core.component.powersensor.PowerSensorRPCClient;
import com.viam.sdk.core.component.powersensor.PowerSensorRPCService;
import com.viam.sdk.core.component.sensor.Sensor;
import com.viam.sdk.core.component.sensor.SensorRPCClient;
import com.viam.sdk.core.component.sensor.SensorRPCService;
import com.viam.sdk.core.component.servo.Servo;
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
                ArmRPCService::new,
                ArmRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                AudioIn.SUBTYPE,
                AudioInServiceGrpc.SERVICE_NAME,
                AudioInRPCService::new,
                AudioInRPCClient::new
         ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Base.SUBTYPE,
                BaseServiceGrpc.SERVICE_NAME,
                BaseRPCService::new,
                BaseRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Board.SUBTYPE,
                BoardServiceGrpc.SERVICE_NAME,
                BoardRPCService::new,
                BoardRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Button.SUBTYPE,
                ButtonServiceGrpc.SERVICE_NAME,
                ButtonRPCService::new,
                ButtonRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Camera.SUBTYPE,
                CameraServiceGrpc.SERVICE_NAME,
                CameraRPCService::new,
                CameraRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Encoder.SUBTYPE,
                EncoderServiceGrpc.SERVICE_NAME,
                EncoderRPCService::new,
                EncoderRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Gantry.SUBTYPE,
                GantryServiceGrpc.SERVICE_NAME,
                GantryRPCService::new,
                GantryRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Generic.SUBTYPE,
                GenericServiceGrpc.SERVICE_NAME,
                GenericRPCService::new,
                GenericRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Gripper.SUBTYPE,
                GripperServiceGrpc.SERVICE_NAME,
                GripperRPCService::new,
                GripperRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Motor.SUBTYPE,
                MotorServiceGrpc.SERVICE_NAME,
                MotorRPCService::new,
                MotorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                MovementSensor.SUBTYPE,
                MovementSensorServiceGrpc.SERVICE_NAME,
                MovementSensorRPCService::new,
                MovementSensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                PoseTracker.SUBTYPE,
                PoseTrackerServiceGrpc.SERVICE_NAME,
                PoseTrackerRPCService::new,
                PoseTrackerRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                PowerSensor.SUBTYPE,
                PowerSensorServiceGrpc.SERVICE_NAME,
                PowerSensorRPCService::new,
                PowerSensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Sensor.SUBTYPE,
                SensorServiceGrpc.SERVICE_NAME,
                SensorRPCService::new,
                SensorRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Servo.SUBTYPE,
                ServoServiceGrpc.SERVICE_NAME,
                ServoRPCService::new,
                ServoRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Switch.SUBTYPE,
                SwitchServiceGrpc.SERVICE_NAME,
                SwitchRPCService::new,
                SwitchRPCClient::new
        ));

        // SERVICES
        Registry.registerSubtype(new ResourceRegistration<>(
                DataManager.SUBTYPE,
                DataManagerServiceGrpc.SERVICE_NAME,
                DataManagerRPCClient::new
        ));
        Registry.registerSubtype(new ResourceRegistration<>(
                Sensors.SUBTYPE,
                SensorsServiceGrpc.SERVICE_NAME,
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
    private final Map<Common.ResourceName, Resource> compositeByName = new HashMap<>();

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
     * <p>A composite ({@link MultiApiResource}) is added under one name per API it serves, each
     * holding that API's sub-resource. Either every name is added or, if any is invalid or taken,
     * none is.
     *
     * @param resource The resource to add
     */
    public synchronized void add(final Resource resource) throws DuplicateResourceException {
        if (resource instanceof MultiApiResource) {
            addComposite(resource, (MultiApiResource) resource);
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

    private void addComposite(final Resource composite, final MultiApiResource multi) {
        final String bareName = composite.getName().getName();
        final Map<Common.ResourceName, Resource> toAdd = new LinkedHashMap<>();

        // Check every API before adding anything.
        for (final Subtype api : multi.getApis()) {
            Registry.lookupSubtype(api);
            final Common.ResourceName name = Resource.named(api, bareName);
            if (resources.containsKey(name)) {
                throw new DuplicateResourceException(name);
            }
            final Resource sub = multi.resourceForApi(api).orElseThrow(() -> new IllegalArgumentException(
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

    private static boolean sameApi(final Common.ResourceName a, final Common.ResourceName b) {
        return a.getNamespace().equals(b.getNamespace())
                && a.getType().equals(b.getType())
                && a.getSubtype().equals(b.getSubtype());
    }

    /**
     * Get the composite stored under the given name, if that name belongs to one.
     *
     * @param name The per-API name of the resource, e.g. {@code rdk:component:camera/dev}
     * @return The composite (a {@link Resource} that is a {@link MultiApiResource}), or empty if the
     * name belongs to an ordinary resource or is not managed
     */
    public synchronized Optional<Resource> getComposite(final Common.ResourceName name) {
        return Optional.ofNullable(compositeByName.get(name));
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
        final Resource composite = compositeByName.get(name);
        if (composite != null) {
            try {
                composite.close();
            } finally {
                final List<Common.ResourceName> names = new ArrayList<>();
                for (final Map.Entry<Common.ResourceName, Resource> entry : compositeByName.entrySet()) {
                    if (entry.getValue() == composite) {
                        names.add(entry.getKey());
                    }
                }
                for (final Common.ResourceName memberName : names) {
                    compositeByName.remove(memberName);
                    resources.remove(memberName);
                    unindexShortName(memberName);
                }
            }
            return;
        }
        try {
            final Resource resource = resources.get(name);
            resource.close();
        } finally {
            resources.remove(name);
            unindexShortName(name);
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
