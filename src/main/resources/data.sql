INSERT INTO member (
                     email
                   , password
                   , username
                   , birth
                   , role
) VALUES
         ("userA@handscope.kr", "$2a$12$MDg0f2DM0vMO1ikRF3ocJeh5VV/np5YIQrlQ9yVEJntuPnCmzn/KS", "userA", now(),"USER")
       , ("userB@handscope.kr", "$2a$12$MDg0f2DM0vMO1ikRF3ocJeh5VV/np5YIQrlQ9yVEJntuPnCmzn/KS", "userB", now(),"USER")
       , ("userC@handscope.kr", "$2a$12$MDg0f2DM0vMO1ikRF3ocJeh5VV/np5YIQrlQ9yVEJntuPnCmzn/KS", "userC", now(),"USER")
       , ("userD@handscope.kr", "$2a$12$MDg0f2DM0vMO1ikRF3ocJeh5VV/np5YIQrlQ9yVEJntuPnCmzn/KS", "userD", now(),"USER")
       , ("userE@handscope.kr", "$2a$12$MDg0f2DM0vMO1ikRF3ocJeh5VV/np5YIQrlQ9yVEJntuPnCmzn/KS", "userE", now(),"USER");
