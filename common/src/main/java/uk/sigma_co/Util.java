package uk.sigma_co;

import net.minecraft.world.phys.Vec3;

public class Util {

    /**
     * <p> Source inspiration - https://stackoverflow.com/q/35504205
     * <p> Posted by JacoJazz
     * <p> Retrieved 2026-07-17, License - CC BY-SA 3.0
     * */
    public static Vec3 reflect(Vec3 vector, Vec3 normal) {
        double velocityDotProduct = vector.dot(normal);
        Vec3 reflectVector = new Vec3(vector.x() - 2 * velocityDotProduct * normal.x, vector.y() - 2 * velocityDotProduct * normal.y, vector.z() - 2 * velocityDotProduct * normal.z);
        return reflectVector;
    }


}
