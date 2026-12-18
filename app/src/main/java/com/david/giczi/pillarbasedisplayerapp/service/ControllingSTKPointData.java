package com.david.giczi.pillarbasedisplayerapp.service;
import com.david.giczi.pillarbasedisplayerapp.MainActivity;
import com.david.giczi.pillarbasedisplayerapp.utils.PointIdType;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControllingSTKPointData {

    public List<STKPoint> parsedDataList;
    public double valueE;
    private final PointIdType stkPointIdType;
    private final String stkPointIdValue;

    public ControllingSTKPointData(PointIdType stkPointIdType, String stkPointIdValue)  {
        this.stkPointIdType = stkPointIdType;
        this. stkPointIdValue = stkPointIdValue;
        calcPillarBaseCoordinates();
        parseInputAndTheoreticalSTKData();
        Collections.sort(parsedDataList);
    }

    private void parseInputAndTheoreticalSTKData() throws NumberFormatException {
        parsedDataList = new ArrayList<>();
        for (Point pillarBasePoint : MainActivity.PILLAR_BASE_COORDINATES) {
             for (Point stkPoint : MainActivity.STK_POINT_LIST) {
                    if( getPointIdentifier(pillarBasePoint.getPointID()).equals(stkPoint.getPointID()) ){
               parsedDataList.add(new STKPoint(pillarBasePoint, stkPoint));
       }
    }
 }
        if( parsedDataList.isEmpty() ){
            throw new NumberFormatException();
        }
    }

    public String getLinearDifferenceData(STKPoint point) {
        AzimuthAndDistance centerToDesignPoint =
                new AzimuthAndDistance(MainActivity.PILLAR_BASE_COORDINATES.get(0), point.getTeoPoint());
        AzimuthAndDistance centerToSTKPoint =
                new AzimuthAndDistance(MainActivity.PILLAR_BASE_COORDINATES.get(0), point.getStkPoint());
        if( Double.isNaN(centerToDesignPoint.calcAzimuth()) ) {
            return "0\" 0.0cm";
        }
        double deltaAzimuthInSec = 3600 * Math.toDegrees(centerToDesignPoint.calcAzimuth() - centerToSTKPoint.calcAzimuth());
        double E = 100 * centerToDesignPoint.calcDistance() * deltaAzimuthInSec / (3600 * 180 / Math.PI);
        valueE = (int) (10 * E) / 10.0;
        return (deltaAzimuthInSec > 0 ? "+" : "") + (int) deltaAzimuthInSec + "\" " +
                (deltaAzimuthInSec > 0 ? "+" : "") + valueE + "cm";
    }

    public String getDeltaDistanceData(STKPoint point){
        AzimuthAndDistance centerToDesignPoint =
                new AzimuthAndDistance(MainActivity.PILLAR_BASE_COORDINATES.get(0), point.getTeoPoint());
        AzimuthAndDistance centerToSTKPoint =
                new AzimuthAndDistance(MainActivity.PILLAR_BASE_COORDINATES.get(0), point.getStkPoint());
        DecimalFormat df = new DecimalFormat("0.000m");
        if( Double.isNaN(centerToDesignPoint.calcAzimuth()) ) {
            return df.format(centerToSTKPoint.calcDistance());
        }
        return df.format(centerToDesignPoint.calcDistance() - centerToSTKPoint.calcDistance() )
                .replace(",", ".");
    }

    private String getPointIdentifier(String pointNumber) {

        String identifier = pointNumber;

        if( stkPointIdType == PointIdType.PREFIX) {
            identifier = stkPointIdValue + identifier;
        }
        else if( stkPointIdType == PointIdType.POSTFIX) {
            identifier = identifier + stkPointIdValue;
        }

        return identifier;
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
