(ns my-api.core
  (:require [compojure.core :refer :all]
            [compojure.route :as route]
            [ring.adapter.jetty :refer [run-jetty]]
            [ring.middleware.json :refer [wrap-json-body wrap-json-response]]))

(defonce db
  (atom [{:id 1 :name "Miau" :species "gato"}
         {:id 2 :name "Rex"  :species "cachorro"}]))

(defn next-id []
  (->> @db (map :id) (reduce max 0) inc))

(defn get-all-pets [_]
  {:status 200 :body @db})

(defn get-pet [id _]
 
  (if-let [pet (some #(when (= (:id %) id) %) @db)]
    (do {:status 200 :body pet})
    (do {:status 404 :body {:error "Not found"}})))

(defn create-pet [req]
  (let [body (:body req)
        id (next-id)
        pet (assoc body :id id)]
    (swap! db conj pet)
    {:status 201 :body pet}))

(defroutes app-routes
  (GET "/pets" req (get-all-pets req))
  (GET "/pets/:id" req (get-pet (Integer/parseInt (get-in req [:params :id])) req))
  (POST "/pets" req (create-pet req))

  (route/not-found {:status 404 :body {:error "Not found"}}))

(def app
  (-> app-routes
      (wrap-json-body {:keywords? true})
      wrap-json-response))

(defn -main [& _args]
  (let [port (or (some-> (System/getenv "PORT") Integer/parseInt) 3000)]
    (println "Iniciando servidor na porta" port)
    (run-jetty app {:port port :join? true})))