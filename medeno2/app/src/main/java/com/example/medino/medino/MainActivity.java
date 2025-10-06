package com.example.medino.medino;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    final Context context = this;


    /**
     * The {@link android.support.v4.view.PagerAdapter} that will provide
     * fragments for each of the sections. We use a
     * {@link FragmentPagerAdapter} derivative, which will keep every
     * loaded fragment in memory. If this becomes too memory intensive, it
     * may be best to switch to a
     * {@link android.support.v4.app.FragmentStatePagerAdapter}.
     */
    private SectionsPagerAdapter mSectionsPagerAdapter;
    /**
     * The {@link ViewPager} that will host the section contents.
     */
    private ViewPager mViewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (getIntent().getBooleanExtra("EXIT", false))
        {
            Toast.makeText(this, "Ausschalten", Toast.LENGTH_SHORT).show();
            //finish();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Create the adapter that will return a fragment for each of the two
        // primary sections of the activity.
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        // Set up the ViewPager with the sections adapter.
        mViewPager = (ViewPager) findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);

        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(mViewPager);


        SharedPreferences username = getSharedPreferences("user",0);
        String user = username.getString("username","nothing");

       if(user == "nothing"){
         AlertDialog();
       }
    }
    /**
     * Autor Nils
     *
     * Erstellung des action bar
     * @return true
     */

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        MenuItem item = (MenuItem) menu.findItem(R.id.action_settings);
        SharedPreferences username = getSharedPreferences("user",0);
        String user = username.getString("username","nothing");
        item.setTitle("Username: "+user);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            AlertDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    /**
     * Autor Nils
     *
     * A {@link FragmentPagerAdapter} that returns a fragment corresponding to
     * one of the sections/tabs/pages.
     */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {

        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            // getItem is called to instantiate the fragment for the given page.
            // Return a PlaceholderFragment (defined as a static inner class below).
            if(position == 0)
                return Tab1.newInstance(position);
            else if(position == 1)
                return Tab2.newInstance(position);
            return null;
        }

        @Override
        public int getCount() {
            // Show 2 total pages.
            return 2;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            switch (position) {
                case 0:
                    return getResources().getString(R.string.Fragebogen);
                case 1:
                    return getResources().getString(R.string.Info);
            }
            return null;
        }
    }
    /**
     * Autor Nils
     *
     * Erstellung des Username
     * @return true
     */
    public void AlertDialog(){

        // get username.xml view
        LayoutInflater li = LayoutInflater.from(context);
        View userView = li.inflate(R.layout.username, null);

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);

        // set userview.xml to alertdialog builder
        alertDialogBuilder.setView(userView);

        final EditText userInput = (EditText) userView.findViewById(R.id.editText2);

        // set dialog message
        alertDialogBuilder.setCancelable(false).setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int id) {
                dialog.cancel();
            }
        })
                .setNegativeButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {

                        // get user input and set it to result
                        // edit text
                        String user = userInput.getText().toString();
                        SharedPreferences username = getSharedPreferences("user",0);
                        SharedPreferences.Editor editor = username.edit();
                        editor.putString("username",user);
                        editor.commit();
                        recreate();
                    }
                });

        // create alert dialog
        AlertDialog alertDialog = alertDialogBuilder.create();

        // show it
        alertDialog.show();

        Button b = alertDialog.getButton(DialogInterface.BUTTON_NEGATIVE);
        b.setTextColor(Color.BLUE);

        Button b1 = alertDialog.getButton(DialogInterface.BUTTON_POSITIVE);
        b1.setTextColor(Color.BLUE);

    }
}
