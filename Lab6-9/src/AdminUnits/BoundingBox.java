package AdminUnits;

public class BoundingBox {
    private double xmin;
    private double ymin;
    private double xmax;
    private double ymax;
    private boolean isEmpty;

    public BoundingBox() {
        isEmpty = true;
    }

    public BoundingBox(BoundingBox bb) {
        if (bb.isEmpty()) {
            isEmpty = true;
        } else {
            isEmpty = false;
            this.xmin = bb.xmin;
            this.ymin = bb.ymin;
            this.xmax = bb.xmax;
            this.ymax = bb.ymax;
        }
    }

    public BoundingBox(double xmin, double ymin, double xmax, double ymax) {
        this.xmin = xmin;
        this.ymin = ymin;
        this.xmax = xmax;
        this.ymax = ymax;
    }

    public double getXmin() throws BoundingBoxException {
        if (isEmpty) {
            throw new BoundingBoxException("This BoundingBox is empty");
        }
        return xmin;
    }

    private void setXmin(double x) {
        xmin = x;
    }

    public double getYmin() throws BoundingBoxException {
        if (isEmpty) {
            throw new BoundingBoxException("This BoundingBox is empty");
        }
        return ymin;
    }

    private void setYmin(double y) {
        ymin = y;
    }

    public double getXmax() throws BoundingBoxException {
        if (isEmpty) {
            throw new BoundingBoxException("This BoundingBox is empty");
        }
        return xmax;
    }

    private void setXmax(double x) {
        xmax = x;
    }

    public double getYmax() throws BoundingBoxException {
        if (isEmpty) {
            throw new BoundingBoxException("This BoundingBox is empty");
        }
        return ymax;
    }

    private void setYmax(double y) {
        ymax = y;
    }


    /**
     * Expands {@code BoundingBox} so that the point ({@code x}, {@code y}) lies in it.
     * If it were empty, it will contain only the specified point.
     *
     * @param x coordinate x.
     * @param y coordinate y.
     */
    public void addPoint(double x, double y) {
        if (isEmpty()) {
            isEmpty = false;
            setXmin(x);
            setXmax(x);
            setYmax(y);
            setYmin(y);
        } else {
            if (x > getXmax()) {
                setXmax(x);
            } else if (x < getXmin()) {
                setXmin(x);
            }
            if (y > getYmax()) {
                setYmax(y);
            } else if (y < getYmin()) {
                setYmin(y);
            }
        }
    }

    /**
     * Checks, if {@code BoundingBox} contains the point ({@code x}, {@code y}).
     *
     * @param x coordinate x.
     * @param y coordinate y.
     * @return {@code true} if BoundingBox contains the specified point, else {@code false}.
     */
    public boolean contains(double x, double y) {
        return x >= getXmin() && x <= getXmax() && y >= getYmin() && y <= getYmax();
    }

    /**
     * Checks, if {@code BoundingBox} contains the {@code BoundingBox bb}.
     *
     * @param bb box to be checked if is contained.
     * @return {@code true} if BoundingBox contains the specified box, else {@code false}.
     */
    boolean contains(BoundingBox bb) {
        if (bb.isEmpty()) {
            return true;
        }
        return (getXmax() >= bb.getXmax() && getXmin() <= bb.getXmin() && getYmax() >= bb.getYmax() && getYmin() <= bb.getYmin());
    }

    /**
     * Checks, if {@code BoundingBox} intersects the {@code BoundingBox bb}.
     *
     * @param bb box to be checked if intersects.
     * @return {@code true} if BoundingBox intersects the specified box, else {@code false}.
     */
    boolean intersects(BoundingBox bb) {
        if (bb.isEmpty() || isEmpty()) {
            return false;
        }
        return !(bb.getXmin() > getXmax() ||
                bb.getYmin() > getYmax() ||
                bb.getXmax() < getXmin() ||
                bb.getYmax() < getYmin());
    }

    /**
     * Creates smallest possible new box containing both {@code this} and {@code bb}.
     *
     * @param bb another box.
     * @return new expanded box.
     */
    BoundingBox add(BoundingBox bb) {
        if (bb.isEmpty()) {
            return new BoundingBox(this);
        }
        if (isEmpty()) {
            return new BoundingBox(bb);
        }
        return new BoundingBox(Math.min(getXmin(), bb.getXmin()), Math.min(getYmin(), bb.getYmin()), Math.max(getXmax(), bb.getXmax()), Math.max(getYmax(), bb.getYmax()));
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public boolean equals(Object o) {
        if (o instanceof BoundingBox bb) {
            if (bb.isEmpty()) {
                return isEmpty();
            }
            if (!isEmpty()) {
                return bb.getXmin() == getXmin() && bb.getYmin() == getYmin() && bb.getXmax() == getXmax() && bb.getYmax() == getYmax();
            }
        }
        return false;
    }

    double getCenterX() throws BoundingBoxException {
        return (getXmax() + getXmin()) / 2;
    }

    double getCenterY() throws BoundingBoxException {
        return (getYmax() + getYmin()) / 2;
    }

    double haversine(double val) {
        return Math.pow(Math.sin(val / 2), 2);
    }

    /**
     * Function calculating distance between points on the Earth based on the haversine formula.
     *
     * @param y1 latitude of the first point
     * @param x1 longitude of the first point
     * @param y2 latitude of the second point
     * @param x2 longitude of the second point
     * @return calculated distance
     */
    double calculateDistance(double y1, double x1, double y2, double x2) {
        double dLat = Math.toRadians((y2 - y1));
        double dLong = Math.toRadians((x2 - x1));

        y1 = Math.toRadians(y1);
        y2 = Math.toRadians(y2);

        double a = haversine(dLat) + Math.cos(y1) * Math.cos(y2) * haversine(dLong);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return 6371.0 * c;
    }

    /**
     * Calculates the distance between the center of {@code this} and the center of {@code bbox}.
     *
     * @param bbx box, to which the distance is calculated.
     * @return distance between the boxes.
     */
    double distanceTo(BoundingBox bbx) throws BoundingBoxException {
        return calculateDistance(this.getCenterY(), this.getCenterX(), bbx.getCenterY(), bbx.getCenterX());
    }

    public String toString() {
        try {
            return String.format("((%.5f, %.5f), (%.5f, %.5f))", getXmin(), getYmin(), getXmax(), getYmax());
        } catch (BoundingBoxException _) {
            return "(Empty)";
        }
    }

    public BoundingBox copy() {
        return new BoundingBox(this);
    }

}
