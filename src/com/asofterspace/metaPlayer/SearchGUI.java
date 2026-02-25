/**
 * Unlicensed code created by A Softer Space, 2026
 * www.asofterspace.com/licenses/unlicense.txt
 */
package com.asofterspace.metaPlayer;

import com.asofterspace.toolbox.gui.Arrangement;
import com.asofterspace.toolbox.gui.GuiUtils;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class SearchGUI {

	private GUI gui;
	private SongCtrl songCtrl;

	private JDialog dialog;
	private JLabel labelArtist;
	private JTextField searchArtistField;
	private JLabel labelTitle;
	private JTextField searchTitleField;
	private JPanel buttonRow;
	private JButton searchButton;
	private JButton cancelButton;


	public SearchGUI(GUI gui, SongCtrl songCtrl) {

		this.gui = gui;
		this.songCtrl = songCtrl;

		this.searchArtistField = new JTextField();
		this.searchTitleField = new JTextField();

		createGUI();
	}

	private JDialog createGUI() {

		// Create the window
		this.dialog = new JDialog(gui.getMainFrame(), MetaPlayer.PROGRAM_TITLE + " - Search", true);
		GridBagLayout dialogLayout = new GridBagLayout();
		dialog.setLayout(dialogLayout);
		dialog.getRootPane().setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

		// Populate the window
		labelArtist = new JLabel();
		labelArtist.setText("Artist name(s) contain:");
		dialog.add(labelArtist, new Arrangement(0, 0, 1.0, 0.0));

		searchArtistField.setPreferredSize(new Dimension(75, 20));
		dialog.add(searchArtistField, new Arrangement(0, 1, 1.0, 0.0));

		labelTitle = new JLabel();
		labelTitle.setText("Title contains:");
		dialog.add(labelTitle, new Arrangement(0, 2, 1.0, 0.0));

		searchTitleField.setPreferredSize(new Dimension(75, 20));
		dialog.add(searchTitleField, new Arrangement(0, 3, 1.0, 0.0));

		buttonRow = new JPanel();
		GridLayout buttonRowLayout = new GridLayout(1, 3);
		buttonRowLayout.setHgap(8);
		buttonRow.setLayout(buttonRowLayout);
		dialog.add(buttonRow, new Arrangement(0, 4, 1.0, 0.0));

		searchButton = new JButton("Search");
		searchButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String artistSearchStr = searchArtistField.getText();
				String titleSearchStr = searchTitleField.getText();

				songCtrl.selectSongsOfArtistAndName(artistSearchStr, titleSearchStr);
				songCtrl.sort(SortCriterion.ARTIST);
				gui.regenerateSongList();

				dialog.dispose();
			}
		});
		buttonRow.add(searchButton);

		cancelButton = new JButton("Cancel");
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialog.dispose();
			}
		});
		buttonRow.add(cancelButton);

		// Set the preferred size of the dialog
		int width = 500;
		int height = 300;
		dialog.setSize(width, height);
		dialog.setPreferredSize(new Dimension(width, height));

		return dialog;
	}

	public void show(Color fgColorCol, Color bgColorCol) {

		dialog.setBackground(bgColorCol);
		dialog.setForeground(fgColorCol);
		dialog.getRootPane().setBackground(bgColorCol);
		dialog.getRootPane().setForeground(fgColorCol);
		dialog.getContentPane().setBackground(bgColorCol);
		dialog.getContentPane().setForeground(fgColorCol);
		labelArtist.setBackground(bgColorCol);
		labelArtist.setForeground(fgColorCol);
		searchArtistField.setBackground(bgColorCol);
		searchArtistField.setForeground(fgColorCol);
		labelTitle.setBackground(bgColorCol);
		labelTitle.setForeground(fgColorCol);
		searchTitleField.setBackground(bgColorCol);
		searchTitleField.setForeground(fgColorCol);
		buttonRow.setBackground(bgColorCol);
		buttonRow.setForeground(fgColorCol);
		searchButton.setBackground(bgColorCol);
		searchButton.setForeground(fgColorCol);
		cancelButton.setBackground(bgColorCol);
		cancelButton.setForeground(fgColorCol);

		GuiUtils.centerAndShowWindow(dialog);
	}

}
