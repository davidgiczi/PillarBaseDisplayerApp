package com.david.giczi.pillarbasedisplayerapp.service;
import com.david.giczi.pillarbasedisplayerapp.MainActivity;
import java.util.List;

public class ControllingSTKPointData {


    public ControllingSTKPointData() {
        calcPillarBaseCoordinates();
    }

    private void calcPillarBaseCoordinates(){
        List<String> inputData;
        if( MainActivity.BASE_DATA == null ){
            return;
        }
        else {
            inputData = MainActivity.BASE_DATA;
        }

        Point center = new Point(inputData.get(1),
                Double.parseDouble(inputData.get(2)),
                Double.parseDouble(inputData.get(3)));
        Point direction = new Point(inputData.get(4),
                Double.parseDouble(inputData.get(5)),
                Double.parseDouble(inputData.get(6)));

        if( MainActivity.IS_WEIGHT_BASE ){
            PillarCoordsForWeightBase calculatorForWeightBase =
                    new PillarCoordsForWeightBase(center, direction);
            calculatorForWeightBase.setDistanceOnTheAxis(Double.parseDouble(inputData.get(7)));
            calculatorForWeightBase.setHorizontalDistanceBetweenPillarLegs(Double.parseDouble(inputData.get(8)));
            calculatorForWeightBase.setVerticalDistanceBetweenPillarLegs(Double.parseDouble(inputData.get(9)));
            calculatorForWeightBase.setHorizontalSizeOfHoleOfPillarLeg(Double.parseDouble(inputData.get(10)));
            calculatorForWeightBase.setVerticalSizeOfHoleOfPillarLeg(Double.parseDouble(inputData.get(11)));
            calculatorForWeightBase.setAngleValueBetweenMainPath(Double.parseDouble(inputData.get(12)));
            calculatorForWeightBase.setAngularMinuteValueBetweenMainPath(Double.parseDouble(inputData.get(13)));
            calculatorForWeightBase.setAngularSecondValueBetweenMainPath(Double.parseDouble(inputData.get(14)));
            calculatorForWeightBase.setSideOfAngle("0".equals(inputData.get(15)));
            calculatorForWeightBase.calculatePillarPoints();
            MainActivity.PILLAR_BASE_COORDINATES = calculatorForWeightBase.getPillarPoints();
        }
        else {
            PillarCoordsForPlateBase calculatorForPlateBase =
                    new PillarCoordsForPlateBase(center, direction);
            calculatorForPlateBase.setHorizontalSizeOfHole(Double.parseDouble(inputData.get(7)));
            calculatorForPlateBase.setVerticalSizeOfHole(Double.parseDouble(inputData.get(8)));
            calculatorForPlateBase.setHorizontalDistanceFromTheSideOfHole(Double.parseDouble(inputData.get(9)));
            calculatorForPlateBase.setVerticalDistanceFromTheSideOfHole(Double.parseDouble(inputData.get(10)));
            calculatorForPlateBase.setAngleValueBetweenMainPath(Double.parseDouble(inputData.get(11)));
            calculatorForPlateBase.setAngularMinuteValueBetweenMainPath(Double.parseDouble(inputData.get(12)));
            calculatorForPlateBase.setAngularSecondValueBetweenMainPath(Double.parseDouble(inputData.get(13)));
            calculatorForPlateBase.setSideOfAngle("0".equals(inputData.get(14)));
            calculatorForPlateBase.calculatePillarPoints();
            MainActivity.PILLAR_BASE_COORDINATES = calculatorForPlateBase.getPillarPoints();
        }
        MainActivity.PILLAR_BASE_COORDINATES.add(direction);
    }
}
