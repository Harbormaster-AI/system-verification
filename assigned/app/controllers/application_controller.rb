class ApplicationController < ActionController::Base
    def health
        render plain: "Ruby on Rails application assigned is running", status: :ok
    end
end