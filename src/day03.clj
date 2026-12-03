(ns day03
  (:require [clojure.string :as str]))

(defn parse [s]
  (set (for [[y line] (map-indexed vector (str/split-lines (str/trim s)))
             [x c]    (map-indexed vector line)
             :when (= c \#)]
         [x y])))

(defn count-squares [trees]
  (let [rows (group-by second trees)]
    (count
     (for [[y row] rows
           :let [xs (sort (map first row))]
           [i x1] (map-indexed vector xs)
           x2     (drop (inc i) xs)
           :let [d (- x2 x1)]
           :when (and (trees [x1 (+ y d)])
                      (trees [x2 (+ y d)]))]
       [x1 y d]))))

(defn -main [] (println (count-squares (parse (slurp "inputs/03.txt")))))

(defn count-rotated [trees]
  (count
   (for [[px py] trees
         [qx qy] trees
         :let [dx (- qx px) dy (- qy py)]
         :when (and (pos? dx) (>= dy 0))
         :when (and (trees [(- px dy) (+ py dx)])
                    (trees [(- qx dy) (+ qy dx)]))]
     1)))

(defn -main []
  (let [t (parse (slurp "inputs/03.txt"))]
    (println (count-squares t) (count-rotated t))))
