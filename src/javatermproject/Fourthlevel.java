package javatermproject;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
public class Fourthlevel extends JPanel implements KeyListener{
	JFrame game= new JFrame();
	JLabel timeleft=new JLabel();
	final int[] timeLeft = {100};
	JLabel character;
	JLabel balloon;
	boolean canHurt = true;
	Timer extraImageFallTimer;
	ImageIcon ladderImage = new ImageIcon("ladder.png");
	JLabel ladder = new JLabel(ladderImage);


	JLabel b;
	JLabel infopanel=new JLabel();
	JLabel scoreLabel = new JLabel("Score: 0");
	ArrayList<Point> balloonVelocities = new ArrayList<>();
	ArrayList<Integer> ySpeeds = new ArrayList<>();
	final int GRAVITY = 1;
	ArrayList<JLabel> balloons = new ArrayList<>();
	ArrayList<Integer> balloonLevels = new ArrayList<>();
	ArrayList<Boolean> balloonDirections = new ArrayList<>();
	int lives=3;
	JLabel lifef=new JLabel(new ImageIcon("heart.png"));
	JLabel lifes=new JLabel(new ImageIcon("heart.png"));
	JLabel lifel=new JLabel(new ImageIcon("heart.png"));
	JLabel Extratime=new JLabel("+10 SECONDS!");
	ImageIcon image= new ImageIcon("extratime.png");
	JLabel extraimage=new JLabel(image);
	Timer timeBonusDisplayTimer;
	int splitCount = 0;
	JLabel extraScoreItem = null;
	int orcharsize=16;
	int scale=3;
	int charsize= orcharsize*scale;
	int column=16;
	int row=12;
	int screenwidth=column*charsize;
	int screenheight=row*charsize;
	int x=50;
	int y = screenheight - charsize;
	ImageIcon stand=new ImageIcon("prepare.png");
	ImageIcon r1=new ImageIcon("rightfirst.png");
	ImageIcon r2=new ImageIcon("walkright.png");
	ImageIcon r3=new ImageIcon("rightfinal.png");
	ImageIcon l1=new ImageIcon("leftfirst.png");
	ImageIcon l2=new ImageIcon("walkleft.png");
	ImageIcon l3=new ImageIcon("leftfinal.png");
	ImageIcon extrascore=new ImageIcon("extrascore.png");
	ImageIcon[] redballoons= {
			new ImageIcon("firstred.png"),
			new ImageIcon("secondred.png"),
			new ImageIcon("thirdred.png"),
			new ImageIcon("lastred.png")
			};
	ImageIcon[] bulletFrames = {
		    new ImageIcon("bullet0.png"),
		    new ImageIcon("bullet1.png"),
		    new ImageIcon("bullet2.png"),
		    new ImageIcon("bullet3.png"),
		    new ImageIcon("bullet4.png"),
		    new ImageIcon("bullet5.png")
		    };
	ImageIcon[] explosionFrames = {
	        new ImageIcon("4pat1.png"),
	        new ImageIcon("4pat2.png"),
	        new ImageIcon("4pat3.png"),
	        new ImageIcon("4pat4.png")
	    };
	ImageIcon back=new ImageIcon("lastlevelbck.png");
	JLabel background=new JLabel(back);
	ImageIcon platformm = new ImageIcon("platform.png");
	ImageIcon platformm2 = new ImageIcon("platform.png");
	JLabel platform = new JLabel(platformm);
	JLabel platform2 = new JLabel(platformm2);
	


	public Fourthlevel() {
		game.setExtendedState(JFrame.MAXIMIZED_BOTH);
		balloon = new JLabel(redballoons[3]);
		int balloonStartX = 300; 
		int balloonStartY = 100;
		platform.setBounds(700, 400, platformm.getIconWidth(), platformm.getIconHeight());
		platform2.setBounds(650, 480, platformm.getIconWidth(), platformm.getIconHeight());
		balloon.setBounds(balloonStartX, balloonStartY, redballoons[3].getIconWidth(), redballoons[3].getIconHeight());
		balloon.setOpaque(false);
		character=new JLabel(stand);
		background.setLayout(null);
		background.setPreferredSize(new Dimension(screenwidth,screenheight));
		character.setBounds(x,y+45,100,100);
		background.add(character);
		game.setVisible(true);
		game.setContentPane(background);
		background.add(character);
		background.addKeyListener(this);
		background.setFocusable(true);
		game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.add(balloon);
		balloons.add(balloon);
		balloonLevels.add(0);
		balloonDirections.add(true); 
		balloonVelocities.add(new Point(2, -12));
		ySpeeds.add(-10);  
		background.requestFocusInWindow();
		this.add(extraimage);
		
		Timer moveBalloons = new Timer(30, e -> {
		    for (int i = 0; i < balloons.size(); i++) {
		        JLabel b = balloons.get(i);
		        Point velocity = balloonVelocities.get(i);
		        velocity.y += 0.99999999999999999998888888888; 
		        int newX = b.getX() + velocity.x;
		        int newY = b.getY() + velocity.y;
		        b.setLocation(newX, newY);

		        Rectangle balloonBounds = new Rectangle(newX, newY, b.getWidth(), b.getHeight());
		        Rectangle platformBounds = platform.getBounds();
		        Rectangle platformBounds2 = platform2.getBounds();
		        if (balloonBounds.intersects(platformBounds)||balloonBounds.intersects(platformBounds2)) {
		            velocity.y = -19;
		            newY = platform.getY() - b.getHeight();
		        } else if (newY >= screenheight - 70) {
		            velocity.y = -32;
		        }


		        int leftWall = 20;
		        int rightWall = 1500;

		        if (newX <= leftWall || newX >= rightWall - b.getWidth()) {
		            velocity.x *= -0.99999999999;
		        }


		        balloonVelocities.set(i, velocity);
		    }
		});
		moveBalloons.start();
		Timer checkCollision = new Timer(30, new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	for (int i = 0; i < balloons.size(); i++) {
		    	    JLabel b = balloons.get(i);
		    	    if (character.getBounds().intersects(b.getBounds())) {
		    	        loseLife();
		    	        break;
		    	    }
		    	}

		    }
		});

		checkCollision.start();
		extraImageFallTimer = new Timer(30, new ActionListener() {
		    int dy = 3;
		    public void actionPerformed(ActionEvent e) {
		        if (extraimage != null && extraimage.isVisible()) {
		            int currentY = extraimage.getY();
		            if (currentY + extraimage.getHeight() < screenheight) {
		                extraimage.setLocation(extraimage.getX(), currentY + dy);

		                if (character.getBounds().intersects(extraimage.getBounds())) {
		                    timeLeft[0] += 10;
		                    timeleft.setText("Time Left: " + timeLeft[0]);
		                    extraimage.setVisible(false);
		                    ((Timer) e.getSource()).stop();
		                }

		            } else {
		                extraimage.setVisible(false);
		                ((Timer) e.getSource()).stop();
		            }
		        }
		    }
		});
		extraImageFallTimer.start();

		
		this.setFocusable(true);           
		this.requestFocusInWindow(); 
		this.add(extraimage);
		setFocusable(true);
		requestFocusInWindow();
		addKeyListener(this);    
		game.addKeyListener(this);
		game.setFocusable(true);
		game.requestFocusInWindow();
		timeleft.setFont(new Font("Arial", Font.BOLD, 70));
		timeleft.setForeground(Color.WHITE);
		timeleft.setBounds(1270, 10, 120, 80);  
		background.add(timeleft);
		final int[] timeLeft = {100};
		infopanel.setBackground(Color.BLACK);
		infopanel.setOpaque(true); 
		infopanel.setBounds(0, screenheight+150, screenwidth, 60);
		infopanel.setLayout(null);
		background.add(infopanel);
		scoreLabel.setFont(new Font("Arial", Font.BOLD, 30));
		scoreLabel.setForeground(Color.WHITE);
		scoreLabel.setBounds(20, 5, 300, 40);
		scoreLabel.setBounds(20, 10, 300, 30);
		infopanel.add(scoreLabel);
		lifef.setBounds(200, 5, 300, 40);
		lifes.setBounds(250, 5, 300, 40);
		lifel.setBounds(300, 5, 300, 40);
		infopanel.add(lifef);
		infopanel.add(lifes);
		infopanel.add(lifel);
		background.add(platform);
		background.add(platform2);

		Timer countdownTimer = new Timer(1000, new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        timeLeft[0]--;
		        timeleft.setText(""+timeLeft[0]);
		        if (timeLeft[0] <= 0) {
		            ((Timer) e.getSource()).stop();
		            System.exit(0);  
		        }
		    }
		});
		countdownTimer.start();
		Extratime.setFont(new Font("Arial", Font.BOLD, 32));
		Extratime.setForeground(Color.YELLOW);
		Extratime.setBounds(400, 200, 200, 50); 
		Extratime.setVisible(false);
		background.add(Extratime);
		extraimage.setBounds(600, 300, image.getIconWidth(), image.getIconHeight());
		background.add(extraimage);
		extraimage.setVisible(false);
		ladder.setBounds(300, screenheight - 3 * charsize, ladderImage.getIconWidth(), ladderImage.getIconHeight());
		background.add(ladder);
		
	}
	int score = 0;

	void increasescore(int amount) {
	    score += amount;
	    scoreLabel.setText("Score: " + score);
	}

	void loseLife() {
	    if (!canHurt) return;  

	    canHurt = false;     
	    Timer hurtCooldown = new Timer(20000, e -> canHurt = true); 
	    hurtCooldown.setRepeats(false);
	    hurtCooldown.start();

	    lives--;

	    if (lives == 2) {
	        lifel.setVisible(false);
	    } else if (lives == 1) {
	        lifes.setVisible(false);
	    } else if (lives <= 0) {
	        lifef.setVisible(false);
	        gameOver();
	    }
	}

	void gameOver() {
	    JOptionPane.showMessageDialog(this, "Game Over!You died.");
	    System.exit(0);
	}
public void keyPressed(KeyEvent e){
		
		int key=e.getKeyCode();
		Rectangle characterBounds = character.getBounds();
	    Rectangle ladderBounds = ladder.getBounds();
		boolean onLadder = characterBounds.intersects(ladderBounds);
		if(key==KeyEvent.VK_RIGHT) {
		    x += 8;

		    int leftWall = 20; 
		    int rightWall = 1500; 

		    if (x > rightWall - character.getWidth()) {
		        x = rightWall - character.getWidth();
		    }
		    if (x < leftWall) {
		        x = leftWall;
		    }


		    character.setBounds(x, y+45, 100, 100);
		    
		    ImageIcon[] toright= {r1,r2,r3};
		    int d=100;
		    Timer timerr=new Timer(d,new ActionListener() {
		        int i=0;
		        public void actionPerformed(ActionEvent m) {
		            character.setIcon(toright[i]);
		            i++;
		            if(i>=toright.length) {
		                ((Timer) m.getSource()).stop();
		            }
		        }
		    });
		    timerr.start();
		}
				
				
		else if(key==KeyEvent.VK_LEFT) {
			
		    x -= 8;
		    int leftWall = 20;  
		    int rightWall = 1500; 
		    if (x < leftWall) {
		        x = leftWall;
		    }
		    if (x > rightWall - character.getWidth()) {
		        x = rightWall - character.getWidth();
		    }

		    character.setBounds(x, y+45, 100, 100);
		    
		    ImageIcon[] toleft= {l1,l2,l3};
		    int delay=100;
		    Timer timer=new Timer(delay,new ActionListener() {
		        int h=0;
		        public void actionPerformed(ActionEvent e) {
		            character.setIcon(toleft[h]);
		            h++;
		            if(h>=toleft.length) {
		                ((Timer) e.getSource()).stop();
		            }
		        }
		    });
		    timer.start();
		}
		else if(key==KeyEvent.VK_ENTER) {
			shootBullet();
		}
		
		else if (key == KeyEvent.VK_UP) {
	        if (onLadder) {
	            y -= 8;  
	            character.setBounds(x, y + 45, 100, 100);
	        }
	        if (!onLadder) {
	     
	            y += 5; 
	            if (y > screenheight - charsize) {
	                y = screenheight - charsize;  
	            }
	            character.setBounds(x, y + 45, 100, 100);
	        }
	    }
	    else if (key == KeyEvent.VK_DOWN) {

	        if (onLadder) {
	            y += 8; 
	            character.setBounds(x, y + 45, 100, 100);
	        }
	        if (!onLadder) {
	          
	            if (y > screenheight - charsize) {
	                y = screenheight - charsize;
	            }
	            character.setBounds(x, y + 45, 100, 100);
	        }
	    }
		
	
	}



	
	void shootBullet() {
	    int bulletWidth = bulletFrames[0].getIconWidth();
	    int bulletHeight = bulletFrames[0].getIconHeight();
	    
	    JLabel bullet = new JLabel(bulletFrames[0]);
	    bullet.setBounds(character.getX() + character.getWidth() / 2 - bulletWidth / 2, character.getY() - bulletHeight, bulletWidth, bulletHeight);

	    background.add(bullet);

	    background.setComponentZOrder(bullet, 0);
	    background.repaint();

	    Timer shoot = new Timer(30, new ActionListener() {
	        int frame = 0;
	        public void actionPerformed(ActionEvent e) {
	            bullet.setLocation(bullet.getX(), bullet.getY() - 15);
	            frame = (frame + 1) % bulletFrames.length;
	            bullet.setIcon(bulletFrames[frame]);

	            for (int i = 0; i < balloons.size(); i++) {
	                JLabel b = balloons.get(i);
	                if (bullet.getBounds().intersects(b.getBounds())) {
	                    ((Timer) e.getSource()).stop();
	                    background.remove(bullet);

	                    int finalI = i;
	                    SwingUtilities.invokeLater(() -> explodeAndSplit(finalI));

	                    background.repaint();
	                    return;
	                }
	            }
	            if (bullet.getBounds().intersects(extraimage.getBounds())) {
	                ((Timer) e.getSource()).stop();
	                background.remove(bullet);
	                background.remove(extraimage); 
	                background.repaint();

	                timeLeft[0] += 10; 
	                Extratime.setVisible(true);

	                Timer hideBonusText = new Timer(2000, evt -> {
	                    Extratime.setVisible(false);
	                });
	                hideBonusText.setRepeats(false);
	                hideBonusText.start();
	            }


	            if (bullet.getY() < 0) {
	                ((Timer) e.getSource()).stop();
	                background.remove(bullet);
	                background.repaint();
	            }
	        }
	    });
	    shoot.start();
	}




	private void explodeAndSplit(int index) {
	    if (index >= balloons.size()) return;

	    JLabel balloon = balloons.get(index);
	    int level = balloonLevels.get(index);
	    if (Math.random() < 0.3) { 
	        Random rand = new Random();
	        int randomX = rand.nextInt(screenwidth - extraimage.getWidth());
	        extraimage.setBounds(randomX, 0, image.getIconWidth(), image.getIconHeight());
	        extraimage.setVisible(true);
	        add(extraimage);
	        setComponentZOrder(extraimage, 0); 
	        extraImageFallTimer.start();
	    }

	    Timer explosionTimer = new Timer(100, new ActionListener() {
	        int frame = 0;
	        public void actionPerformed(ActionEvent e) {
	            if (frame < explosionFrames.length) {
	                balloon.setIcon(explosionFrames[frame++]);
	            } else {
	                ((Timer) e.getSource()).stop();

	                background.remove(balloon);
	                balloons.remove(index);
	                increasescore(50);
	                balloonLevels.remove(index);
	                balloonDirections.remove(index);
	                balloonVelocities.remove(index);

	                background.repaint();
	                if (level < 3) {
	                    addSplitBalloons(balloon.getX(), balloon.getY(), level + 1);
	                }

	                if (balloons.isEmpty()) {
	                    Gameover done=new Gameover();
	                    done.setVisible(true);
	                }
	            }
	        }
	    });
	    explosionTimer.start();

	    if (Math.random() < 0.5) {
	        ImageIcon icon = extrascore;
	        extraScoreItem = new JLabel(icon);
	        extraScoreItem.setBounds(balloon.getX(), balloon.getY(), icon.getIconWidth(), icon.getIconHeight());
	        background.add(extraScoreItem);
	        Timer fallTimer = new Timer(30, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                if (extraScoreItem != null) {
	                    extraScoreItem.setLocation(extraScoreItem.getX(), extraScoreItem.getY() + 5);
	                    if (extraScoreItem.getY() > screenheight) {
	                        ((Timer) e.getSource()).stop();
	                        background.remove(extraScoreItem);
	                        extraScoreItem = null;
	                        background.repaint();
	                    }
	                }
	            }
	        });
	        fallTimer.start();
	        
	        Timer fallTimerr = new Timer(30, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                if (extraScoreItem != null) {
	                    extraScoreItem.setLocation(extraScoreItem.getX(), extraScoreItem.getY() + 5);

	                    if (extraScoreItem.getBounds().intersects(character.getBounds())) {
	                        increasescore(1000); 
	                        background.remove(extraScoreItem);
	                        extraScoreItem = null;
	                        background.repaint();
	                        ((Timer) e.getSource()).stop();
	                    }
	                    if (extraScoreItem.getY() > screenheight - 70) {
	                        background.remove(extraScoreItem);
	                        extraScoreItem = null;
	                        background.repaint();
	                        ((Timer) e.getSource()).stop();
	                    }
	                }
	            }
	        });
	        fallTimerr.start();
	    }
	    Random rand = new Random();
	    int chance = rand.nextInt(100); 

	    if (chance < 20) {  
	        extraimage.setVisible(true);
	        extraImageFallTimer.start();

	        timeLeft[0] += 10;
	        Extratime.setVisible(true);
	        extraimage.setVisible(true);
	        Timer bonusLabelTimer = new Timer(1000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                Extratime.setVisible(false);
	            }
	        });
	        bonusLabelTimer.setRepeats(false);
	        bonusLabelTimer.start();
	    }

	    Timer gameLoop = new Timer(30, new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            
	            if (extraimage.isVisible() && character.getBounds().intersects(extraimage.getBounds())) {
	                timeLeft[0] += 10;
	                timeleft.setText("Time Left: " + timeLeft[0]);
	                extraimage.setVisible(false);
	            }
	        }
	    });
	    gameLoop.start();


	}



	private void addSplitBalloons(int x, int y, int level) {
	    for (int dx : new int[]{-30, 30}) {
	        ImageIcon icon = redballoons[redballoons.length - 1 - level];
	        JLabel newBalloon = new JLabel(icon);
	        newBalloon.setBounds(x + dx, y, icon.getIconWidth(), icon.getIconHeight());
	        background.add(newBalloon);


	        int insertIndex = 0;
	        for (; insertIndex < balloonLevels.size(); insertIndex++) {
	            if (balloonLevels.get(insertIndex) > level) {
	                break;
	            }
	        }

	        balloons.add(insertIndex, newBalloon);
	        balloonLevels.add(insertIndex, level);
	        balloonDirections.add(insertIndex, dx < 0);
	        balloonVelocities.add(insertIndex, new Point(dx < 0 ? -2 : 2, -12));
	    }
	    background.repaint();
	}




	public void keyReleased(KeyEvent e) {
		character.setIcon(stand);
	}
	public void keyTyped(KeyEvent e) {}
}

