# Puma can serve each request in a thread from an internal thread pool.

max_threads_count = ENV.fetch("RAILS_MAX_THREADS", 5).to_i
min_threads_count = ENV.fetch("RAILS_MIN_THREADS", max_threads_count).to_i

threads min_threads_count, max_threads_count

# Bind to all network interfaces to support Docker deployments.

bind "tcp://0.0.0.0:#{ENV.fetch('PORT', 3000)}"

environment ENV.fetch("RAILS_ENV", "development")

pidfile ENV["PIDFILE"] if ENV["PIDFILE"]

plugin :tmp_restart
