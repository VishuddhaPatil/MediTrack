package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.MedicalEntity;

public class EntityTest {

    // Temporary concrete implementation
    static class TestMedicalEntity extends MedicalEntity {

        public TestMedicalEntity(int id) {
            super(id);
        }

        @Override
        public String getEntityType() {
            return "TEST MEDICAL ENTITY";
        }
    }

    public static void main(String[] args) {

        TestMedicalEntity entity =
                new TestMedicalEntity(101);

        System.out.println("===== ENTITY TEST =====");

        entity.displayEntityInfo();

        System.out.println(
                "Type: " + entity.getEntityType()
        );

        entity.setActive(false);

        System.out.println(
                "Updated Active Status: " + entity.isActive()
        );

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
