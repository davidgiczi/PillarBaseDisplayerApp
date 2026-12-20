package com.david.giczi.pillarbasedisplayerapp.service;

import androidx.annotation.NonNull;

public class STKPoint implements Comparable<STKPoint> {

    private int id;
    private final Point teoPoint;
    private final Point stkPoint;


    public STKPoint(Point teoPoint, Point stkPoint) {
        setPointId(teoPoint.getPointID());
        this.teoPoint = teoPoint;
        this.stkPoint = stkPoint;
    }

    public Point getTeoPoint() {
        return teoPoint;
    }

    public Point getStkPoint() {
        return stkPoint;
    }

    public void setPointId(String pointId) {
        String[] pointData = pointId.split("_");
        this.id = pointData.length > 1 ?
                Integer.parseInt(pointData[1]) : 0;
    }

    @Override
    public int compareTo(STKPoint stkPoint) {
        return Integer.compare(this.id, stkPoint.id);
    }

    @NonNull
    @Override
    public String toString() {
        return "STKPoint{" +
                "id=" + id +
                ", teoPoint=" + teoPoint.writePointForRTK() +
                ", stkPoint=" + stkPoint.writePointForRTK() +
                '}';
    }

}
